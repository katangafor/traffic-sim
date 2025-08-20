(ns drive-a-car.core-test
  (:require [clojure.test :refer :all]
            [drive-a-car.core :refer :all]))

(deftest test-drive-unsafe-from-rest
  (testing "Accelerating from rest for one time step"
    (with-redefs [drive-a-car.core/dt 0.1]
      (let [result (drive-unsafe {:x 0 :v 0 :a 5})]
        (is (= (:v result) 0.5))
        (is (= (:x result) 0.05))
        (is (= (:a result) 5))))))
