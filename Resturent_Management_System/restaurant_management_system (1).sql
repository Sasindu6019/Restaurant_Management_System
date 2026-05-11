-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 11, 2026 at 10:35 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `restaurant_management_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `items`
--

CREATE TABLE `items` (
  `id` int(11) NOT NULL,
  `itemName` varchar(250) DEFAULT NULL,
  `price` double DEFAULT NULL,
  `category` varchar(250) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `items`
--

INSERT INTO `items` (`id`, `itemName`, `price`, `category`) VALUES
(3, 'Hoppers', 30, 'Breakfrist'),
(4, 'Egg Hoppers', 100, 'Breakfrist'),
(5, 'String Hoppers', 70, 'Breakfrist'),
(6, 'Pancake', 100, 'Breakfrist'),
(7, 'Toast Bread', 100, 'Breakfrist'),
(8, 'Rice and Curry', 400, 'Lunch'),
(9, 'Lamprais', 500, 'Lunch'),
(10, 'Crab Curry', 800, 'Lunch'),
(11, 'Kottu Roti', 1000, 'Dinner'),
(12, 'Egg Roti', 130, 'Dinner'),
(13, 'Biriyani', 1500, 'Dinner'),
(14, 'Fried Rice', 1200, 'Dinner');

-- --------------------------------------------------------

--
-- Table structure for table `login`
--

CREATE TABLE `login` (
  `users` varchar(50) NOT NULL,
  `passwords` varchar(12) NOT NULL,
  `q1answer` varchar(50) NOT NULL,
  `q2ansewr` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `login`
--

INSERT INTO `login` (`users`, `passwords`, `q1answer`, `q2ansewr`) VALUES
('Sasi@gmail.com', 'Sasi@1234', 'Sasi', 'shaggy');

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `order_id` int(11) NOT NULL,
  `item_id` int(11) DEFAULT NULL,
  `Ouantity` int(11) DEFAULT NULL,
  `dates` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`order_id`, `item_id`, `Ouantity`, `dates`) VALUES
(1, 3, 0, '2025-08-09'),
(2, 3, 3, '2025-08-09'),
(3, 4, 1, '2025-08-09'),
(4, 5, 1, '2025-08-09'),
(5, 6, 1, '2025-08-09'),
(6, 7, 1, '2025-08-09'),
(7, 3, 2, '2025-08-09'),
(8, 5, 2, '2025-08-09'),
(9, 3, 3, '2025-08-09'),
(10, 5, 4, '2025-08-09'),
(11, 6, 4, '2025-08-09'),
(12, 3, 4, '2025-08-11'),
(13, 4, 3, '2025-08-11'),
(14, 6, 1, '2025-08-11'),
(15, 8, 1, '2025-08-11'),
(16, 10, 3, '2025-08-11'),
(17, 11, 4, '2025-08-11'),
(18, 13, 2, '2025-08-11'),
(19, 13, 4, '2025-08-11'),
(20, 6, 2, '2025-08-14'),
(21, 4, 4, '2025-08-14'),
(22, 3, 4, '2025-08-14'),
(23, 5, 4, '2025-08-14'),
(24, 3, 4, '2025-08-20'),
(25, 4, 4, '2025-08-20'),
(26, 5, 2, '2025-08-20'),
(27, 3, 2, '2025-08-20'),
(28, 4, 3, '2025-08-20'),
(29, 3, 1, '2026-05-11'),
(30, 6, 2, '2026-05-11');

-- --------------------------------------------------------

--
-- Table structure for table `payment`
--

CREATE TABLE `payment` (
  `payment_id` int(11) NOT NULL,
  `amount` double DEFAULT NULL,
  `dates` date DEFAULT NULL,
  `times` time NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payment`
--

INSERT INTO `payment` (`payment_id`, `amount`, `dates`, `times`) VALUES
(1, 220, '2025-08-09', '12:18:23'),
(2, 847, '2025-08-09', '12:52:39'),
(3, 561.6, '2025-08-11', '14:49:28'),
(4, 3024, '2025-08-11', '15:03:30'),
(5, 10500, '2025-08-11', '15:16:54'),
(6, 648, '2025-08-14', '09:35:48'),
(7, 432, '2025-08-14', '11:35:47'),
(8, 396, '2025-08-20', '22:43:53'),
(9, 253, '2026-05-11', '13:53:36');

-- --------------------------------------------------------

--
-- Table structure for table `staff`
--

CREATE TABLE `staff` (
  `staffId` int(11) NOT NULL,
  `name` varchar(250) DEFAULT NULL,
  `idNumber` varchar(12) DEFAULT NULL,
  `jobRole` varchar(250) DEFAULT NULL,
  `contactNumber` varchar(10) DEFAULT NULL,
  `salary` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `staff`
--

INSERT INTO `staff` (`staffId`, `name`, `idNumber`, `jobRole`, `contactNumber`, `salary`) VALUES
(2, 'Sasindu', '123456789123', 'Manager', '0123456789', 587522),
(7, 'dfghj', '4567y', 'Manager', '345678', 80000);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `items`
--
ALTER TABLE `items`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `login`
--
ALTER TABLE `login`
  ADD PRIMARY KEY (`users`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`order_id`),
  ADD KEY `item_id` (`item_id`);

--
-- Indexes for table `payment`
--
ALTER TABLE `payment`
  ADD PRIMARY KEY (`payment_id`);

--
-- Indexes for table `staff`
--
ALTER TABLE `staff`
  ADD PRIMARY KEY (`staffId`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `items`
--
ALTER TABLE `items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `order_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT for table `payment`
--
ALTER TABLE `payment`
  MODIFY `payment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `staff`
--
ALTER TABLE `staff`
  MODIFY `staffId` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`item_id`) REFERENCES `items` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
