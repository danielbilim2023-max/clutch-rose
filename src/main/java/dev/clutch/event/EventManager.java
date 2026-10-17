package dev.clutch.event;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.movement.Ad;
import dev.clutch.utils.movement.Cd;
import dev.clutch.utils.movement.Dd;
import dev.clutch.utils.movement.Jd;

@Environment(EnvType.CLIENT)
public class EventManager implements IEventManager {
   private final Map<Object, List<Cd>> f107;
   private final Map<Class<?>, List<Cd>> f109;
   private final Supplier<List<Cd>> f110;
   private final Map<Class<?>, List<Cd>> f108;
   private final List<uc> f111 = new CopyOnWriteArrayList<>();
   private static final java.util.Set<String> f112 = java.util.Collections.synchronizedSet(new java.util.HashSet<>());

   // Print each distinct listener exception only once so a failing per-frame handler
   // cannot flood the log with thousands of identical stack traces.
   private static void m147(Throwable t) {
      try {
         java.io.StringWriter sw = new java.io.StringWriter();
         t.printStackTrace(new java.io.PrintWriter(sw));
         String key = sw.toString();
         if (f112.add(key)) {
            System.err.println(key);
         }
      } catch (Throwable ignored) {
      }
   }

   private void m146(List<Cd> listeners, Class<?> klass, Object object, boolean staticOnly) {
      while (klass != null) {
         Dd.Hd v5 = null;
         Method[] result = klass.getDeclaredMethods();

         Method[] v6 = result;
         int v7 = v6.length;

         for (int v8 = 0; v8 < v7; v8++) {
            Method v9 = v6[v8];
            if (this.m147(v9, staticOnly)) {
               if (Dd.requireLambdaFactoryRegistration() && v5 == null) {

                  v5 = this.m148(klass);
               }

               listeners.add(new Dd(v5, klass, object, v9));
            }
         }

         klass = klass.getSuperclass();
      }
   }

   private List<Cd> m143(Class<?> klass) {
      return this.f108.computeIfAbsent(klass, o -> {

         return this.m145((Class<?>)o, null, true);
      });
   }

   @Override
   public void unsubscribe(Cd listener) {
      List v2 = this.f109.get(listener.getTarget());
      if (v2 != null) {
         Jd.remove(v2, listener);
      }
   }

   @Override
   public void subscribe(Cd listener) {
      this.m141(listener, true);
   }

   private void m140(List<Cd> listeners, boolean check) {
      Iterator result = listeners.iterator();

      Iterator v3 = result;

      while (v3.hasNext()) {
         Cd v4 = (Cd)v3.next();

         this.m141(v4, check);
      }
   }

   public boolean areAllSubscribed(Class<?> staticListener) {
      List v2 = this.f108.get(staticListener);
      if (v2 == null) {
         return false;
      } else {
         Iterator result = v2.iterator();

         Iterator v3 = result;

         while (v3.hasNext()) {
            Cd v4 = (Cd)v3.next();
            if (!this.isSubscribed(v4)) {
               return false;
            }
         }

         return true;
      }
   }

   private Dd.Hd m148(Class<?> klass) {
      for (uc v3 : this.f111) {
         if (klass.getName().startsWith(v3.packagePrefix())) {
            return v3.factory();
         }
      }

      throw new EventException(klass);
   }

   @Override
   public <T extends IListener> T post(T event) {
      List v2 = this.f109.get(event.getClass());
      if (v2 != null) {

         event.setCancelled(false);
         Iterator v3 = v2.iterator();

         do {
            boolean result = v3.hasNext();

            if (!result) {
               break;
            }

            Cd v4 = (Cd)v3.next();

            try {
               v4.call(event);
            } catch (Exception v8) {
               m147(v8);
            }
         } while (!event.isCancelled());
      }

      return (T)event;
   }

   @Override
   public void unsubscribe(Object object) {
      Object result = this.f107.get(object);

      List v2 = (List)result;
      if (v2 != null) {
         this.m142(v2);
         this.f107.remove(object);
      }
   }

   public boolean isSubscribed(Object object) {

      return this.f107.containsKey(object);
   }

   private void m141(Cd listener, boolean check) {

      Object result = this.f109.computeIfAbsent(listener.getTarget(), klass -> {
         Object var10000x = this.f110.get();

         return (List<Cd>)var10000x;
      });

      List v3 = (List)result;
      if (!check || !Jd.contains(v3, listener)) {
         Jd.insert(v3, listener);
      }
   }

   @Override
   public boolean isListening(Class<?> eventClass) {

      List v2 = this.f109.get(eventClass);
      return v2 != null && !v2.isEmpty();
   }

   @Override
   public void unsubscribe(Class<?> klass) {
      List v2 = this.f108.get(klass);
      if (v2 != null) {
         this.m142(v2);
      }
   }

   @Override
   public <T> T post(T event) {
      List<Cd> v2 = this.f109.get(event.getClass());
      if (v2 != null) {
         for (Cd v4 : v2) {
            try {
               v4.call(event);
            } catch (Exception v9) {

               m147(v9);
            }
         }
      }

      return (T)event;
   }

   private void m142(List<Cd> listeners) {
      for (Cd v3 : listeners) {

         this.unsubscribe(v3);
      }
   }

   public boolean areAnySubscribed(Class<?> staticListener) {
      List v2 = this.f108.get(staticListener);
      if (v2 == null) {
         return false;
      } else {
         Iterator result = v2.iterator();

         Iterator v3 = result;

         Cd v4;
         do {

            if (!v3.hasNext()) {
               return false;
            }

            result = (Iterator)v3.next();

            v4 = (Cd)result;
         } while (!this.isSubscribed(v4));

         return true;
      }
   }

   @Override
   public void registerLambdaFactory(String packagePrefix, Dd.Hd factory) {

      this.f111.add(new uc(packagePrefix, factory));
   }

   public static EventManager threadSafe() {
      Map temp2 = Collections.synchronizedMap(new IdentityHashMap());
      ConcurrentHashMap temp3 = new ConcurrentHashMap();
      EventManager result = new EventManager(temp2, temp3, new ConcurrentHashMap<>(), CopyOnWriteArrayList::new);
      return result;
   }

   private boolean m147(Method method, boolean staticOnly) {
      if (staticOnly && !Modifier.isStatic(method.getModifiers())) {
         return false;
      } else {

         if (!method.isAnnotationPresent(EventTarget.class)) {

            return false;
         } else if (method.getReturnType() != void.class) {
            return false;
         } else {
            return method.getParameterCount() != 1 ? false : !method.getParameters()[0].getType().isPrimitive();
         }
      }
   }

   private List<Cd> m145(Class<?> klass, Object object, boolean staticOnly) {
      ArrayList<Cd> result = new ArrayList<>();
      ArrayList v4 = result;
      this.m146(v4, klass, object, staticOnly);
      return new Ad<>(v4);
   }

   @Override
   public void subscribe(Object object) {
      if (!this.f107.containsKey(object)) {
         List temp1 = this.m144(object);

         this.m140(temp1, false);
      }
   }

   public boolean isSubscribed(Cd listener) {
      List v2 = this.f109.get(listener.getTarget());

      boolean v6;
      if (v2 != null && Jd.contains(v2, listener)) {
         v6 = true;
      } else {
         v6 = false;
         
      }

      return v6;
   }

   public boolean isSubscribed(Class<?> staticListener) {
      for (Cd v4 : this.f108.get(staticListener)) {
         if (v4 instanceof Dd v5) {
            if (v5.owner != staticListener) {
               break;
            }

            if (!this.isSubscribed(v4)) {
               return true;
            }
         }
      }

      return true;
   }

   public EventManager(
      Map<Object, List<Cd>> listenerCache,
      Map<Class<?>, List<Cd>> staticListenerCache,
      Map<Class<?>, List<Cd>> listenerMap,
      Supplier<List<Cd>> listenerListFactory
   ) {
      this.f107 = listenerCache;
      this.f108 = staticListenerCache;
      this.f109 = listenerMap;
      this.f110 = listenerListFactory;
   }

   @Override
   public void subscribe(Class<?> klass) {

      List v2 = this.m143(klass);

      this.m140(v2, true);
   }

   public static EventManager threadUnsafe() {
      IdentityHashMap temp2 = new IdentityHashMap();
      IdentityHashMap v3 = new IdentityHashMap();
      EventManager result = new EventManager(temp2, v3, new IdentityHashMap<>(), CopyOnWriteArrayList::new);
      return result;
   }

   private List<Cd> m144(Object object) {
      return this.f107.computeIfAbsent(object, o -> {
         Class temp1 = o.getClass();

         return this.m145(temp1, o, false);
      });
   }

   @Environment(EnvType.CLIENT)
   private static record uc(String packagePrefix, Dd.Hd factory) {
   }
}
