(ns learn-clojure.07-let-and-scope-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.07-let-and-scope :as ex]))

(deftest basic-let-test
  (testing "circle-area"
    (is (< (Math/abs (- 28.27431 (ex/circle-area 3))) 0.001)))
  (testing "bmi"
    (is (< (Math/abs (- 24.691 (ex/bmi 80 1.8))) 0.01))))

(deftest sequential-bindings-test
  (testing "hypotenuse of 3-4-5 triangle"
    (is (< (Math/abs (- 5.0 (ex/hypotenuse 3 4))) 0.001)))
  (testing "hypotenuse of 5-12-13 triangle"
    (is (< (Math/abs (- 13.0 (ex/hypotenuse 5 12))) 0.001))))

(deftest if-let-when-let-test
  (testing "find-and-double - found"
    (is (= 10 (ex/find-and-double {:a 5} :a))))
  (testing "find-and-double - not found"
    (is (= :not-found (ex/find-and-double {:a 5} :b))))
  (testing "maybe-uppercase - with string"
    (is (= "HELLO" (ex/maybe-uppercase "hello"))))
  (testing "maybe-uppercase - with nil"
    (is (nil? (ex/maybe-uppercase nil)))))

(deftest shadowing-test
  (testing "inner x shadows outer x"
    (is (= 12 (ex/shadow-example)))))
