package dev.clutch.utils.misc;

import java.util.Comparator;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Picks exactly one chunk out of a score map and keeps it there.
 *
 * <p>Three rules, applied in this order:</p>
 * <ol>
 *    <li><b>Pick</b> the highest score, with a caller-supplied tie-break so equal scores are
 *        deterministic instead of depending on map iteration order.</li>
 *    <li><b>Lock</b>: a locked chunk is kept while it stays above {@code holdFloor} and no
 *        candidate beats it by {@code lockMargin}.</li>
 *    <li><b>Stability</b>: the current chunk is kept unless a candidate beats it by
 *        {@code stabilityMargin}.</li>
 * </ol>
 *
 * <p>Both the Area Anomaly Signal core and the Sus Chunk Finder flag use this so a flag never
 * jumps between chunks whose scores are effectively tied.</p>
 */
@Environment(EnvType.CLIENT)
public final class StickyChunkSelector {
   private Long current;
   private double currentScore;
   private Long locked;

   public Long select(Map<Long, Double> scores, double holdFloor, double lockMargin,
                      double stabilityMargin, double stabilityFloor, Comparator<Long> tieBreak) {
      Long best = null;
      double bestScore = Double.NEGATIVE_INFINITY;
      for (Map.Entry<Long, Double> entry : scores.entrySet()) {
         Long key = entry.getKey();
         if (key == null) continue;
         double value = entry.getValue();
         if (value > bestScore || (best != null && value == bestScore && tieBreak.compare(key, best) < 0)) {
            best = key;
            bestScore = value;
         }
      }

      if (this.locked != null) {
         double held = scores.getOrDefault(this.locked, 0.0);
         boolean surpassed = best != null && bestScore > held * lockMargin;
         if (held >= holdFloor && !surpassed) {
            best = this.locked;
            bestScore = held;
         } else {
            this.locked = null;
         }
      }

      if (this.current != null && best != null
         && this.currentScore >= stabilityFloor
         && !this.current.equals(best)
         && bestScore != this.currentScore
         && bestScore < this.currentScore * stabilityMargin) {
         best = this.current;
         bestScore = this.currentScore;
      }

      this.current = best;
      this.currentScore = best == null ? 0.0 : bestScore;
      return best;
   }

   /** Score of the chunk returned by the last {@link #select} call. */
   public double score() {
      return this.currentScore;
   }

   public Long current() {
      return this.current;
   }

   /** Freeze the current chunk as the locked one (no-op once a lock exists). */
   public void lockCurrent() {
      if (this.locked == null && this.current != null) {
         this.locked = this.current;
      }
   }

   public boolean isLocked() {
      return this.locked != null;
   }

   public void reset() {
      this.current = null;
      this.currentScore = 0.0;
      this.locked = null;
   }
}
