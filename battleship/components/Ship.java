package battleship.components;

public class Ship {

    public enum ShipType {
       AC("Aircraft Carrier",5),
       BS("Battleship", 4),
       SB("Submarine", 3),
       CR("Cruiser", 3),
       DS("Destroyer",2);

        private final String _name;
        private final int _length;

        ShipType(String name, int length) {
            this._name = name;
            this._length = length;
        }

        public String getName() {
            return _name;
        }

        public int getLength() {
            return _length;
        }
    }

    final private int _length;
    final private Coordinate[] _coordinates;
    final private ShipType _shipType;

    public Ship(Coordinate[] coordinates, ShipType shipType) {
        this._coordinates = Coordinate.getShipCoordinates(coordinates);
        this._length = this._coordinates.length;
        this._shipType = shipType;
    }

    public int getLength() {
        return this._length;
    }

    public ShipType getShipType() {
        return this._shipType;
    }

    public Coordinate[] getCoordinates() {
        return this._coordinates;
    }

    public String coordinatesToString(){
        StringBuilder textCoordinates = new StringBuilder();
        for(Coordinate coordinate : this._coordinates){
            textCoordinates.append(coordinate.getTextCoordinate()).append(" ");
        }
        return textCoordinates.toString();
    }

    public boolean isDestroyed(char[][] boardMatrix){
        for(Coordinate coordinate : this._coordinates){
            int x = coordinate.getX() - 1;
            int y = coordinate.getY() - 1;
            if(boardMatrix[y][x] == 'O'){
                return false;
            }
        }
        return true;
    }

    public static boolean isSankShip(Coordinate shotCoordinate, Board board){
        char[][] boardMatrix = board.getBoard();
        Ship shipDetected = board.foundShip(shotCoordinate);
        if(shipDetected != null){
            return shipDetected.verifyShots(shotCoordinate, boardMatrix);
        }else{
            return false;
        }
    }

    public boolean verifyShots(Coordinate shotCoordinate, char[][] boardMatrix){
        for(Coordinate coordinate : this._coordinates){
            if(coordinate.isEquals(shotCoordinate)){
                continue;
            }
            if(boardMatrix[coordinate.getY() - 1][coordinate.getX() - 1] == 'O'){
                return false;
            }
        }
        return true;
    }

}
