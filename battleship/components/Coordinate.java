package battleship.components;

public class Coordinate {

    final private String _textCoordinate;
    final private int _x;
    final private int _y;

    public Coordinate(String coordinate) {
        this._textCoordinate = coordinate;
        this._y = letterToNumber(coordinate.charAt(0));
        this._x = Integer.parseInt(coordinate.substring(1));
    }

    public int getX() {
        return _x;
    }

    public int getY() {
        return _y;
    }

    public String getTextCoordinate(){
        return _textCoordinate;
    }

    public static boolean isValidCoordinate(String coordinate){
        String pattern = "[A-J](10|[1-9])";
        //Validamos que no sea vacia la cadena proporcionada
        if(coordinate.isEmpty()) throw new IllegalArgumentException("Empty coordinate!");
        //Validamos que la cadena sea de dos caracteres
        if(coordinate.length() != 2)
            if(!coordinate.substring(1).equals("10"))
                throw new IllegalArgumentException("Wrong coordinate format!");
        //Validamos que la cadena sea de dos caracteres y que sean A-J y de 1-10
        if(!coordinate.matches(pattern)) throw new IllegalArgumentException("Wrong coordinate format!");
        return true;
    }

    public static boolean isShipCoordinate(Coordinate[] coordinates, Ship.ShipType shipType){
        //Validamos que sea un par de coordenadas
        if(coordinates.length != 2) throw new IllegalArgumentException("Error! Wrong number of coordinates!");
        //Validamos que el size de las partes sea acorde a lo que se necesita
        if(!(coordinates[0].getX() == coordinates[1].getX() ||
            coordinates[0].getY() == coordinates[1].getY())){
           throw new IllegalArgumentException("Wrong ship location!");
        }
        //Validamos que sea de la longitud del tipo
        int size;
        if(coordinates[0].getX() == coordinates[1].getX()){
            size = Math.abs(coordinates[1].getY() - coordinates[0].getY()) + 1;
        }else{
            size = Math.abs(coordinates[1].getX() - coordinates[0].getX()) + 1;
        }
        if(size != shipType.getLength())
            throw new IllegalArgumentException("Wrong length of the " + shipType.getName() + "!");

        return true;
    }

    public static Coordinate[] getShipCoordinates(Coordinate[] coordinates){
        Coordinate[] shipCoordinates;
        int indiceMenor;
        //Si es la misma columna debemos ver cuantas filas existen
        if(coordinates[0].getX() == coordinates[1].getX()){
            indiceMenor = coordinates[0].getY() < coordinates[1].getY() ? 0 : 1;
            int size = Math.abs(coordinates[1].getY() - coordinates[0].getY()) + 1;
            shipCoordinates = new Coordinate[size];
            for(int i = 0; i < size; i++){
                String coordenada = numberToChar(coordinates[indiceMenor].getY() + i) + "" + coordinates[indiceMenor].getX();
                shipCoordinates[i] = new Coordinate(coordenada);
            }
        }else{
            //Caso en donde es la misma fila
            indiceMenor = coordinates[0].getX() < coordinates[1].getX() ? 0 : 1;
            int size = Math.abs(coordinates[1].getX() - coordinates[0].getX()) + 1;
            shipCoordinates = new Coordinate[size];
            for(int i = 0; i < size; i++){
                String coordenada = numberToChar(coordinates[indiceMenor].getY()) + "" + (coordinates[indiceMenor].getX() + i);
                shipCoordinates[i] = new Coordinate(coordenada);
            }
        }
        return shipCoordinates;
    }

    public static boolean isPutable(Board board, Coordinate[] coordinates){
        char[][] boardMatrix = board.getBoard();
        int length = coordinates.length;
        boolean isVertical = coordinates[0].getX() == coordinates[length-1].getX();

        for(int i = 0; i < length; i++){

            Coordinate coordinate = coordinates[i];
            int xBoard = coordinate.getX() - 1;
            int yBoard = coordinate.getY() - 1;

            if(boardMatrix[yBoard][xBoard] != '~')
                throw new IllegalArgumentException("You placed it too close to another one.");

            if(isVertical){
                //Checamos arriba solo para el primer elemento y en caso de no estar en primera fila
                if(i == 0 && yBoard != 0)
                    if(boardMatrix[yBoard-1][xBoard] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
                //Checamos abajo solo para el ultimo elemento y en caso de no estar en ultima fila
                if(i == length - 1 && yBoard != 9)
                    if(boardMatrix[yBoard+1][xBoard] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
                //Checamos izquierda
                if(xBoard != 0)
                    if(boardMatrix[yBoard][xBoard-1] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
                //Checamos derecha
                if(xBoard != 9)
                    if(boardMatrix[yBoard][xBoard+1] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
            }else{
                //Checamos izquierda solo para el primer elemento y en caso de no estar en primera columna
                if(i == 0 && xBoard != 0)
                    if(boardMatrix[yBoard][xBoard-1] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
                //Checamos derecga solo para el ultimo elemento y en caso de no estar en ultima coluna
                if(i == length - 1 && xBoard != 9)
                    if(boardMatrix[yBoard][xBoard+1] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
                //Checamos arriba
                if(yBoard != 0)
                    if(boardMatrix[yBoard-1][xBoard] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
                //Checamos abajo
                if(yBoard != 9)
                    if(boardMatrix[yBoard+1][xBoard] != '~')
                        throw new IllegalArgumentException("You placed it too close to another one.");
            }

        }

        return true;
    }

    public static boolean isShot(Board board, Coordinate shot){
        char[][] boardMatrix = board.getBoard();
        return boardMatrix[shot.getY() - 1][shot.getX() - 1] == 'O'
                || boardMatrix[shot.getY() - 1][shot.getX() - 1] == 'X';
    }

    public static int letterToNumber(char letter){
        return letter - 64;
    }

    public static char numberToChar(int number){
        return (char)(number + 64);
    }

    public boolean isEquals(Coordinate coordinateCompare){
        return this._textCoordinate.equals(coordinateCompare.getTextCoordinate());
    }

}


