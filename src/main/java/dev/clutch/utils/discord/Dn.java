package dev.clutch.utils.discord;

import java.awt.Color;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import javax.net.ssl.HttpsURLConnection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public class Dn {
   private final String url;
   private String content;
   private String username;
   private final List<Dn.En> embeds = new ArrayList<>();
   private boolean tts;
   private String f1008;

   public void setAvatarUrl(String avatarUrl) {
      this.f1008 = avatarUrl;
   }

   public void execute() throws IOException {
      if (this.content == null && this.embeds.isEmpty()) {
         throw new IllegalArgumentException("Set content or add at least one EmbedObject");
      } else {
         Dn.Kn v1 = new Dn.Kn();
         v1.put("content", this.content);
         v1.put("username", this.username);
         v1.put("avatar_url", this.f1008);
         v1.put("tts", this.tts);
         if (!this.embeds.isEmpty()) {
            ArrayList v2 = new ArrayList();

            for (Dn.En v4 : this.embeds) {
               Dn.Kn v5 = new Dn.Kn();
               v5.put("title", v4.title);
               v5.put("description", v4.description);
               v5.put("url", v4.url);
               if (v4.color != null) {
                  Color v6 = v4.color;
                  int v7 = v6.getRed();
                  v7 = (v7 << 8) + v6.getGreen();
                  v7 = (v7 << 8) + v6.getBlue();
                  v5.put("color", v7);
               }

               Dn$hn v18 = v4.footer;
               Dn$in v21 = v4.image;
               Dn$jn v8 = v4.thumbnail;
               Dn$fn v9 = v4.author;
               List<Dn$gn> v10 = v4.fields;
               if (v18 != null) {
                  Dn.Kn v11 = new Dn.Kn();
                  v11.put("text", v18.m1341());
                  v11.put("icon_url", v18.m1342());
                  v5.put("footer", v11);
               }

               if (v21 != null) {
                  Dn.Kn v22 = new Dn.Kn();
                  v22.put("url", v21.m1343());
                  v5.put("image", v22);
               }

               if (v8 != null) {
                  Dn.Kn v23 = new Dn.Kn();
                  v23.put("url", v8.m1344());
                  v5.put("thumbnail", v23);
               }

               if (v9 != null) {
                  Dn.Kn v24 = new Dn.Kn();
                  v24.put("name", v9.m1335());
                  v24.put("url", v9.m1336());
                  v24.put("icon_url", v9.m1337());
                  v5.put("author", v24);
               }

               ArrayList v25 = new ArrayList();

               for (Dn$gn v13 : v10) {
                  Dn.Kn v14 = new Dn.Kn();
                  v14.put("name", v13.m1338());
                  v14.put("value", v13.m1339());

                  v14.put("inline", v13.m1340());
                  v25.add(v14);
               }

               v5.put("fields", v25.toArray());
               v2.add(v5);
            }

            v1.put("embeds", v2.toArray());
         }

         HttpsURLConnection v16 = (HttpsURLConnection)new URL(this.url).openConnection();
         v16.addRequestProperty("Content-Type", "application/json");
         v16.addRequestProperty("User-Agent", "Java-DiscordWebhook-BY-Gelox_");
         v16.setDoOutput(true);
         v16.setRequestMethod("POST");
         OutputStream v17 = v16.getOutputStream();
         v17.write(v1.toString().getBytes(StandardCharsets.UTF_8));
         v17.flush();
         v17.close();
         v16.getInputStream().close();
         v16.disconnect();
      }
   }

   public void setContent(String content) {

      this.content = content;
   }

   public void setUsername(String username) {

      this.username = username;
   }

   public Dn(String url) {
      this.url = url;
   }

   public void addEmbed(Dn.En embed) {

      this.embeds.add(embed);
   }

   public void setTts(boolean tts) {
      int v2 = -394573962;

      this.tts = tts;
   }

   @Environment(EnvType.CLIENT)
   public static class En {
      private Dn$in image;
      private Dn$fn author;
      private final List<Dn$gn> fields = new ArrayList<>();
      private String description;
      private Dn$jn thumbnail;
      private String title;
      private Color color;
      private Dn$hn footer;
      private String url;

      public Dn.En setUrl(String url) {
         int v2 = 1255898329;

         this.url = url;
         return this;
      }

      public Dn.En setImage(String url) {
         Dn$in temp1 = new Dn$in(url);
         this.image = temp1;

         return this;
      }

      public Dn.En setDescription(String description) {
         this.description = description;

         return this;
      }

      public Dn.En addField(String name, String value, boolean inline) {
         List result = this.fields;
         Dn$gn temp1 = new Dn$gn(name, value, inline);

         result.add(temp1);
         return this;
      }

      public Dn.En setThumbnail(String url) {
         this.thumbnail = new Dn$jn(url);

         return this;
      }

      public Dn.En setFooter(String text, String icon) {
         int v3 = 955428063;

         Dn$hn temp1 = new Dn$hn(text, icon);
         this.footer = temp1;
         return this;
      }

      public Dn.En setAuthor(String name, String url, String icon) {

         Dn$fn temp1 = new Dn$fn(name, url, icon);
         this.author = temp1;
         return this;
      }

      public Dn.En setColor(Color color) {
         int v3 = 1227360329;

         this.color = color;
         return this;
      }

      public Dn.En setTitle(String title) {
         this.title = title;
         int v2 = -658892825;

         return this;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static class Kn {
      private final HashMap<String, Object> f1007 = new HashMap<>();

      void put(String key, Object value) {
         if (value != null) {
            this.f1007.put(key, value);
            
         }
      }

      private String m1345(String string) {
         StringBuilder result = new StringBuilder().append("\"").append((Object)string);
         int v3 = -938301580;


         return result.append("\"").toString();
      }

      @Override
      public String toString() {
         StringBuilder v1 = new StringBuilder();
         Set<Entry<String, Object>> v2 = this.f1007.entrySet();
         v1.append("{");
         int v3 = 0;

         for (Entry<String, Object> v5 : v2) {
            Object v6 = v5.getValue();
            v1.append(this.m1345((String)v5.getKey())).append(":");
            if (v6 instanceof String) {
               v1.append(this.m1345(String.valueOf(v6)));
            } else if (v6 instanceof Integer) {
               v1.append(Integer.valueOf(String.valueOf(v6)));
            } else if (v6 instanceof Boolean) {
               v1.append(v6);
            } else if (v6 instanceof Dn.Kn) {
               v1.append(v6);
            } else if (v6.getClass().isArray()) {
               v1.append("[");

               int v7 = Array.getLength(v6);

               for (int v8 = 0; v8 < v7; v8++) {
                  v1.append(Array.get(v6, v8).toString()).append(v8 != v7 - 1 ? "," : "");
               }

               v1.append("]");
            }

            v3++;
            v1.append(v3 == v2.size() ? "}" : ",");
         }

         return v1.toString();
      }

      
   }
}
