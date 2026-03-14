(ns learn-clojure.06-destructuring-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.06-destructuring :as ex]))

(deftest vector-destructuring-test
  (testing "first-and-second"
    (is (= [10 20] (ex/first-and-second [10 20 30])))
    (is (= [1 2] (ex/first-and-second [1 2]))))
  (testing "head-and-tail"
    (is (= {:head 1 :tail '(2 3)} (ex/head-and-tail [1 2 3])))
    (is (= {:head :a :tail '(:b)} (ex/head-and-tail [:a :b])))))

(deftest map-destructuring-test
  (testing "full-name"
    (is (= "John Doe" (ex/full-name {:first "John" :last "Doe"}))))
  (testing "greet-with-default"
    (is (= "Hi, Ada!" (ex/greet-with-default {:name "Ada"})))
    (is (= "Hi, friend!" (ex/greet-with-default {})))))

(deftest nested-destructuring-test
  (testing "city-of"
    (is (= "NYC" (ex/city-of {:address {:city "NYC" :state "NY"}})))))

(deftest let-destructuring-test
  (testing "swap-pair"
    (is (= [2 1] (ex/swap-pair [1 2])))
    (is (= [:b :a] (ex/swap-pair [:a :b]))))
  (testing "sum-coordinates"
    (is (= 7 (ex/sum-coordinates {:x 3 :y 4})))))
