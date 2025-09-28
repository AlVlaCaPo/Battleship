package battleship.components;

import java.util.Scanner;

public class Game {

    public static Board initialBoard() {
        //Instanciamos el scanner para leer las entradas
        Scanner scanner = new Scanner(System.in);
        //Instanciamos el tablero
        Board board = new Board();
        //Mostramos el tablero
        board.printBoard();
        //Declaramos las dos coordenadas
        Coordinate[] shipCoordinates = new Coordinate[2];
        Ship[] ships =  new Ship[5];
        Ship.ShipType shipType;
        //Generamos el bucle para colocar los barcos
        int iterador = 0;
        boolean hasError = false;
        while(iterador < 5){
            int index = 0;
            //Segun el iterador es el tipo de barco que solicitamos
            shipType = switch (iterador) {
                case 0 -> Ship.ShipType.AC;
                case 1 -> Ship.ShipType.BS;
                case 2 -> Ship.ShipType.SB;
                case 4 -> Ship.ShipType.DS;
                default -> Ship.ShipType.CR;
            };
            //Empezamos con el cacheo de errores para la entrada de datos
            try {
                //Solicitamos las coordenadas del barco
                if(!hasError){
                    System.out.printf("Enter the coordinates of the %s (%d cells):\n", shipType.getName(), shipType.getLength());
                }
                hasError = false;
                String coordinates = scanner.nextLine();
                for (String coordinate : coordinates.split("\\s")) {
                    if (Coordinate.isValidCoordinate(coordinate)) {
                        shipCoordinates[index] = new Coordinate(coordinate);
                        index++;
                    }
                }
                //Si no se detono la excepcion procedemos a ver si es una coordenada valida para generar un barco
                if(Coordinate.isShipCoordinate(shipCoordinates, shipType)){
                    Ship ship = new Ship(shipCoordinates, shipType);
                    if(Coordinate.isPutable(board, ship.getCoordinates())){
                        board.setShip(ship);
                        board.printBoard();
                        ships[iterador] = ship;
                        iterador++;
                    }
                }
            }catch (IllegalArgumentException exception){
                System.out.println("Error! " + exception.getMessage() + " Try again:");
                hasError = true;
            }
        }

        board.setAllShips(ships);
        return board;
    }

    public static void startGame(Board board) {
        System.out.println("\nThe game starts!\n");
        board.printBoardUncovered();
    }

    public static void makeShot(Board board) {
        Scanner scanner = new Scanner(System.in);
        //Declaramos la coordenada del tiro
        Coordinate shotCoordinate;
        String msg;
        char character;
        while (true) {
            try{
                String coordinate = scanner.nextLine();
                if(Coordinate.isValidCoordinate(coordinate)){
                    shotCoordinate = new Coordinate(coordinate);
                    if(Coordinate.isShot(board, shotCoordinate)){
                        character = 'X';
                        if(Ship.isSankShip(shotCoordinate, board)){
                            msg = "You sank a ship! Specify a new target:";
                        }else{
                            msg = "You hit a ship! Try again:";
                        }
                    }else{
                        msg = "You missed! Try again:";
                        character = 'M';
                    }
                    board.setShot(shotCoordinate, character);
//                    board.printBoardUncovered();

                    if(!board.isShipsAlive()){
                        msg = "You sank the last ship. You won. Congratulations!";
                    }

                    System.out.println(msg);
//                    board.printBoard();
                    break;
                }
            }catch (IllegalArgumentException exception){
                System.out.println("Error! You entered the wrong coordinates! Try again:");
            }
        }
    }

    public static void inGameOnePlayer(Board board){
        System.out.println("Take a shot!");
        while(board.isShipsAlive()){
            makeShot(board);
        }
    }

    public static void changeTurn(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter and pass the move to another player");
//        while (true) {
//            String input = scanner.nextLine();
//            if (input.isEmpty()) {
//                break;
//            }
//        }
        scanner.nextLine();
    }

    public static void multiplayerGame(Board boardOne, Board boardTwo){
        int player = 1;
        while(boardOne.isShipsAlive() && boardTwo.isShipsAlive()){
            printBoards(boardOne, boardTwo, player);
            System.out.printf("\nPlayer %d, it's your turn:\n", player);
            if(player  == 1){
                makeShot(boardTwo);
            }else {
                makeShot(boardOne);
            }
            changeTurn();
            player = player == 1 ? 2 : 1;
        }
    }

    public static void printBoards(Board boardOne, Board boardTwo, int player){
        if(player == 1){
            boardTwo.printBoardUncovered();
            System.out.println("---------------------");
            boardOne.printBoardCheck();
        }else{
            boardOne.printBoardUncovered();
            System.out.println("---------------------");
            boardTwo.printBoardCheck();
        }
    }

}
