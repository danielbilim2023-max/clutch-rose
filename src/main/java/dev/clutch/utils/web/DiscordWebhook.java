package dev.clutch.utils.web;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Minimal Discord webhook poster: {@code username} plus one or more embeds.
 *
 * <p>Build embeds with the helpers and call {@link #execute()}; nothing is sent until
 * then, and the module runs it on a background thread so the client never blocks.</p>
 */
@Environment(EnvType.CLIENT)
public final class DiscordWebhook {
   private final String url;
   private String username;
   private final JsonArray embeds = new JsonArray();

   public DiscordWebhook(String url) {
      this.url = url;
   }

   public DiscordWebhook setUsername(String username) {
      this.username = username;
      return this;
   }

   public DiscordWebhook addEmbed(JsonObject embed) {
      this.embeds.add(embed);
      return this;
   }

   /** POSTs the payload. Throws only on transport failure; HTTP status is ignored. */
   public void execute() throws IOException {
      JsonObject payload = new JsonObject();
      if (this.username != null) {
         payload.addProperty("username", this.username);
      }
      payload.add("embeds", this.embeds);

      HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
      HttpRequest request = HttpRequest.newBuilder(URI.create(this.url))
         .header("Content-Type", "application/json")
         .timeout(Duration.ofSeconds(10L))
         .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
         .build();
      try {
         client.send(request, HttpResponse.BodyHandlers.discarding());
      } catch (InterruptedException interrupted) {
         Thread.currentThread().interrupt();
         throw new IOException(interrupted);
      }
   }

   public static JsonObject embed(String title, int color) {
      JsonObject embed = new JsonObject();
      if (title != null) {
         embed.addProperty("title", title);
      }
      embed.addProperty("color", color & 0xFFFFFF);
      return embed;
   }

   public static void addField(JsonObject embed, String name, String value, boolean inline) {
      JsonArray fields = embed.getAsJsonArray("fields");
      if (fields == null) {
         fields = new JsonArray();
         embed.add("fields", fields);
      }
      JsonObject field = new JsonObject();
      field.addProperty("name", name);
      field.addProperty("value", value);
      field.addProperty("inline", inline);
      fields.add(field);
   }

   public static void setFooter(JsonObject embed, String text, String iconUrl) {
      JsonObject footer = new JsonObject();
      footer.addProperty("text", text);
      if (iconUrl != null) {
         footer.addProperty("icon_url", iconUrl);
      }
      embed.add("footer", footer);
   }

   public static void setThumbnail(JsonObject embed, String url) {
      if (url != null) {
         JsonObject thumbnail = new JsonObject();
         thumbnail.addProperty("url", url);
         embed.add("thumbnail", thumbnail);
      }
   }
}
