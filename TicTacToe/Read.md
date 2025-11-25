### Requirements of TicTacToe

1. TicTacToe game board contains n*n dimensions
2. so for now only 2 players can play the game but should support N*N dimesions.
3. Each player have their own identity (symbol, username... etc) 
4. How the player turns can be meaning it should FIFO or random player turns ? so players turns can be one after another 
5. should be also add support for bots ? forget for now 
6. Winning Strategy ( row, column, diagnol ) (design pattern strategy)
7. After each game if it is a draw match then what we should do ?  


Questions:

1. How do you plan to represent the board efficiently?
A. my board representation would be N*N matrix means N will be defined by user


2. How will you optimize win checking? The naive approach checks all rows/columns/diagonals every move - can you do better?
A. This thing can be optimized with hashMaps instead of checking all rows and columns and also diagnols after each and    every move which can be very inefficient

3. What happens when an invalid move is made?
A. we will maintain some sort of tracking mechanism so when a user places a move
   on that particular cell then we will maintain the state of that cell as blocked

4. What's the complete game flow ?
A. so first player 1 will start the game and then after player 2 if any player 
   wins we will stop the game right away and display the winner of that game 
   similarly if it is draw we will display a message saying it is a draw match


Your turn tracking approach : right now we only support for 2 players right we will maintain 
some sort of flag for only two players right if flag is true then player 1 will play or else 
player 2 will play if you want to scale this we can also maintain ArrayDeque first we will insert
all the players in queue and after the player move we will remove from front and again insert it at
back 


class diagram representation 

Cell class
- int row
- int col
- Enum status (Empty, occupied, blocked)
+ getRow()
+ getCol()

Board class
- dimensions 
- Cell[][] = new Cell[dimension][dimension]
+ displayBoard()


Player class
- String username
- String Symbol
+ getUsername()
+ getPlayerSymbol()


Main board class
- Board board
- Player winner
- List<Player> players (for now only two players)
- boolean toggler (decides whom to make the move)
+ initializeBoard()
+ addPlayers()
+ checkWinner() // Winning strategy





