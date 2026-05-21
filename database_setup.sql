CREATE DATABASE IF NOT EXISTS tictactoe_db;
USE tictactoe_db;

CREATE TABLE IF NOT EXISTS settings (
  id INT PRIMARY KEY,
  board_size INT,
  game_mode VARCHAR(20),
  show_timer BOOLEAN,
  show_board_info BOOLEAN,
  show_player_counter BOOLEAN
);
