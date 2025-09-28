package battleship.components;

public class Board {

    final private char[][] _board;
    private Ship[] _ships;

    public Board() {
        this._board = new char[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                this._board[i][j] = '~';
            }
        }
    }

    public void printBoard() {
        System.out.println("  1 2 3 4 5 6 7 8 9 10");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%c ", (char)(65+i));
            for (int j = 0; j < 10; j++) {
                System.out.printf("%c ", this._board[i][j]);
            }
            System.out.println();
        }
    }

    public char[][] getBoard() {
        return this._board;
    }

    public void setShip(Ship shipPlace){
        Coordinate[] coordinates = shipPlace.getCoordinates();
        for(Coordinate coordinate : coordinates){
            this._board[coordinate.getY() - 1][coordinate.getX() - 1] = 'O';
        }
    }

    public void setShot(Coordinate shot, char character){
        this._board[shot.getY() - 1][shot.getX() - 1] = character;
    }

    public void printBoardUncovered(){
        System.out.println("\n  1 2 3 4 5 6 7 8 9 10");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%c ", (char)(65+i));
            for (int j = 0; j < 10; j++) {
                if(this._board[i][j] != 'X' && this._board[i][j] != 'M'){
                    System.out.printf("%c ", '~');
                }else{
                    System.out.printf("%c ", this._board[i][j]);
                }
            }
            System.out.println();
        }
    }

    public void printBoardCheck(){
        System.out.println("\n  1 2 3 4 5 6 7 8 9 10");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%c ", (char)(65+i));
            for (int j = 0; j < 10; j++) {
                if(this._board[i][j] != 'X' && this._board[i][j] != 'M' && this._board[i][j] != 'O'){
                    System.out.printf("%c ", '~');
                }else{
                    System.out.printf("%c ", this._board[i][j]);
                }
            }
            System.out.println();
        }
    }


    public void setAllShips(Ship[] ships){
        this._ships = ships;
    }

    public boolean isShipsAlive(){
        for(Ship ship : this._ships){
            if(!ship.isDestroyed(this._board)){
                return true;
            }
        }
        return false;
    }

    public Ship foundShip(Coordinate shotCoordinate){
        for(Ship ship : this._ships){
            Coordinate[] coordinates = ship.getCoordinates();
            for(Coordinate coordinate : coordinates){
                if(coordinate.isEquals(shotCoordinate)){
                    return ship;
                }
            }
        }
        return null;
    }


}
