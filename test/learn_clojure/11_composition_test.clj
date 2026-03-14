(ns learn-clojure.11-composition-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.11-composition :as ex]))

(deftest comp-test
  (testing "inc-then-double"
    (is (= 8 (ex/inc-then-double 3)))
    (is (= 2 (ex/inc-then-double 0))))
  (testing "get-initials"
    (is (= "JD" (ex/get-initials "John Doe")))
    (is (= "ABC" (ex/get-initials "Alice Bob Charlie")))))

(deftest partial-test
  (testing "add-ten"
    (is (= 15 (ex/add-ten 5)))
    (is (= 10 (ex/add-ten 0))))
  (testing "starts-with-A?"
    (is (= true (ex/starts-with-A? "Alice")))
    (is (= false (ex/starts-with-A? "Bob")))))

(deftest juxt-test
  (testing "min-max"
    (is (= [1 5] (ex/min-max [3 1 4 1 5]))))
  (testing "stats"
    (is (= {:count 5 :sum 15 :min 1 :max 5}
           (ex/stats [1 2 3 4 5])))))

(deftest complement-test
  (testing "remove-blanks"
    (is (= '("a" "b") (ex/remove-blanks ["a" "" "b" ""])))))

(deftest composition-combined-test
  (testing "transform-and-filter"
    (is (= '(16 12) (ex/transform-and-filter [-3 2 5 8 -1 6])))
    (is (= '() (ex/transform-and-filter [-1 -2 -3])))))
