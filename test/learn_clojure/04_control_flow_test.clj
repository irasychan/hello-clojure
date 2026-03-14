(ns learn-clojure.04-control-flow-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.04-control-flow :as ex]))

(deftest if-test
  (testing "pos-neg-zero"
    (is (= :positive (ex/pos-neg-zero 5)))
    (is (= :negative (ex/pos-neg-zero -3)))
    (is (= :zero (ex/pos-neg-zero 0))))
  (testing "safe-divide"
    (is (= 5 (ex/safe-divide 10 2)))
    (is (nil? (ex/safe-divide 10 0)))))

(deftest when-test
  (testing "shout-if-positive"
    (is (= "5!" (ex/shout-if-positive 5)))
    (is (nil? (ex/shout-if-positive -3)))
    (is (nil? (ex/shout-if-positive 0)))))

(deftest cond-test
  (testing "grade"
    (is (= :A (ex/grade 95)))
    (is (= :A (ex/grade 90)))
    (is (= :B (ex/grade 85)))
    (is (= :C (ex/grade 75)))
    (is (= :D (ex/grade 65)))
    (is (= :F (ex/grade 55)))
    (is (= :F (ex/grade 0)))))

(deftest case-test
  (testing "day-type"
    (is (= :weekend (ex/day-type :saturday)))
    (is (= :weekend (ex/day-type :sunday)))
    (is (= :weekday (ex/day-type :monday)))
    (is (= :weekday (ex/day-type :friday)))))

(deftest and-or-test
  (testing "both-positive?"
    (is (= true (ex/both-positive? 1 2)))
    (is (= false (ex/both-positive? -1 2)))
    (is (= false (ex/both-positive? 1 -2))))
  (testing "default-name"
    (is (= "Alice" (ex/default-name "Alice")))
    (is (= "Anonymous" (ex/default-name nil)))))
