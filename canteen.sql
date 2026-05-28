-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3307
-- Generation Time: Apr 11, 2026 at 05:25 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `canteen`
--

-- --------------------------------------------------------

--
-- Table structure for table `items`
--

CREATE TABLE `items` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `price` double NOT NULL,
  `stock` int(11) NOT NULL DEFAULT 50
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `items`
--

INSERT INTO `items` (`id`, `name`, `price`, `stock`) VALUES
(1, 'Idli', 30, 47),
(2, 'Coffee', 20, 48),
(3, 'Sandwich', 50, 48),
(4, 'Dosa', 40, 45),
(5, 'Tea', 15, 47),
(6, 'Vada', 25, 50),
(7, 'Pongal', 35, 50),
(8, 'Upma', 30, 50),
(9, 'Poori', 45, 50),
(10, 'Chapati', 20, 48),
(11, 'Fried Rice', 80, 48),
(12, 'Veg Biryani', 90, 48),
(13, 'Noodles', 70, 50),
(14, 'Burger', 60, 50),
(15, 'Pizza', 120, 50),
(16, 'Juice', 25, 50),
(17, 'Cold Coffee', 40, 47),
(18, 'Vada', 25, 60),
(19, 'Pongal', 35, 40),
(20, 'Upma', 30, 50),
(21, 'Poori', 45, 30),
(22, 'Chapati', 20, 68),
(23, 'Fried Rice', 80, 23),
(24, 'Veg Biryani', 90, 18),
(25, 'Noodles', 70, 30),
(26, 'Burger', 60, 40),
(27, 'Pizza', 120, 15),
(28, 'Juice', 25, 50),
(29, 'Cold Coffee', 40, 32);

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `id` int(11) NOT NULL,
  `student_id` varchar(50) NOT NULL,
  `total` double NOT NULL,
  `date` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`id`, `student_id`, `total`, `date`) VALUES
(1, 'admin', 94.5, '2026-03-29 15:03:29'),
(2, 'admin', 183.75, '2026-03-29 15:07:01'),
(3, 'student1', 84, '2026-03-29 15:10:50'),
(4, 'student1', 84, '2026-03-29 15:10:57'),
(5, 'student2', 173.25, '2026-03-29 15:20:56'),
(6, 'student1', 73.5, '2026-04-01 15:37:59'),
(7, 'student1', 73.5, '2026-04-01 15:38:39'),
(8, 'admin', 157.5, '2026-04-01 15:42:51'),
(9, 'admin', 94.5, '2026-04-09 15:13:05'),
(10, 'admin', 115.5, '2026-04-09 15:19:46'),
(11, 'admin', 115.5, '2026-04-09 15:24:22'),
(12, 'admin', 115.5, '2026-04-09 15:24:31'),
(13, 'admin', 157.5, '2026-04-09 15:32:10'),
(14, 'admin', 157.5, '2026-04-09 15:33:30'),
(15, 'admin', 94.5, '2026-04-10 15:43:36');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`) VALUES
(1, 'admin', '1234'),
(2, 'admin', '1234'),
(3, 'student1', '1111'),
(4, 'student2', '2222'),
(5, 'student3', '3333');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `items`
--
ALTER TABLE `items`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `items`
--
ALTER TABLE `items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=30;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
