(ns drive-a-car.core
  (:gen-class))


(def jetta-initial
  {:x 0 :v 0 :a 5})

(defn drive-unsafe
  [dt {x :x v :v a :a}]
  (let [new-v (+ v (* a dt))
        new-x (+ x (* new-v dt))]
    {:x new-x :v new-v :a a}))

(nth (iterate (partial drive-unsafe 0.01) jetta-initial) 200)

(def safe-follow-distance 10)

(defn drive-safe
  [dt car leader]
  (let [projected-leader (drive-unsafe dt leader)
        projected-car (drive-unsafe dt car)
        projected-distance (- (:x projected-leader) (:x projected-car))]
    (if (< projected-distance safe-follow-distance)
      "FUUCKKK"
      "safe")))

(drive-safe
 1
 {:x 90 :v 10 :a 0}
 {:x 100 :v 10 :a 0})

;; a drive function will return the NEW function of the car. So the idea is that you loop
;; through and make a new vec from the old one.
;; So all drive functions should just return updated car states

;; question about time steps and granularity: right now I've got very large time steps 
;; sorta baked in, if you're going by the acceleration values. Like increasing velocity 
;; by any single digit amount in one second is sorta big. 0 to 60mph = 27 m/s in 5 seconds is
;; about 5 velocity.

;; do you have to bake-in these assumptions about ti
