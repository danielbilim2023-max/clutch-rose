/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kr.EventPriority;

@Target(value={ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface EventHandler {
    public EventPriority vkc() default EventPriority.NORMAL;
}

