import java.util.ArrayList;
import tester.*;
import javalib.impworld.*;
import java.awt.Color;
import javalib.worldimages.*;

class BridgItWorld extends World {
 ArrayList<ArrayList<Cell>> grid;
 int size;
 boolean playerOneTurn;

 BridgItWorld(int size) {
   if (size < 3 || size % 2 == 0) {
     throw new IllegalArgumentException("Size must be an odd number >= 3");
   }
   this.size = size;
   this.grid = new ArrayList<>();
   this.playerOneTurn = true;
   this.initializeGrid();
 }

 // Initializes the grid with cells and links neighbors
 void initializeGrid() {
   for (int row = 0; row < size; row++) {
     ArrayList<Cell> rowList = new ArrayList<>();
     for (int col = 0; col < size; col++) {
       Color green = new Color(0, 62, 31); // Green to use instead of pink
       Color red = new Color(186, 45, 11); // Red to use instead of Magenta
       boolean isEdge = (row == 0 || row == size - 1 || col == 0 || col == size - 1);
       Color color = Color.WHITE;

       if (col == 0 || col == size - 1) {
         if (row % 2 == 0) {
           color = Color.WHITE;
         } else {
           color = Color.green;
         }
       } else if (row == 0 || row == size - 1) {
         if (col % 2 == 0) {
           color = Color.WHITE;
         } else {
           color = Color.red;
         }
       }

       Cell cell = new Cell(color, isEdge, row, col);
       rowList.add(cell);
     }
     grid.add(rowList);
   }

   // Link neighbors
   for (int row = 0; row < size; row++) {
     for (int col = 0; col < size; col++) {
       Cell cell = grid.get(row).get(col);
       if (row > 0) cell.up = grid.get(row - 1).get(col);
       if (row < size - 1) cell.down = grid.get(row + 1).get(col);
       if (col > 0) cell.left = grid.get(row).get(col - 1);
       if (col < size - 1) cell.right = grid.get(row).get(col + 1);
     }
   }
 }

 // Draws the board
 public WorldScene makeScene() {
   WorldScene scene = new WorldScene(size * 40, size * 40);
   for (int row = 0; row < size; row++) {
     for (int col = 0; col < size; col++) {
       Cell cell = grid.get(row).get(col);
       scene.placeImageXY(cell.draw(), col * 40 + 20, row * 40 + 20);
     }
   }
   return scene;
 }

 // Handles clicks
 public void onMouseClicked(Posn pos) {
   int row = pos.y / 40;
   int col = pos.x / 40;
   Cell cell = grid.get(row).get(col);

   if (!cell.isEdge && cell.color == Color.WHITE) {
     if (playerOneTurn) {
       cell.color = Color.green;
     } else {
       cell.color = Color.red;
     }
     playerOneTurn = !playerOneTurn;
   }
 }
}


class Cell {
 Color color;
 Cell left, right, up, down;
 boolean isEdge;
 int row, col;

 Cell(Color color, boolean isEdge, int row, int col) {
   this.color = color;
   this.isEdge = isEdge;
   this.row = row;
   this.col = col;
 }

 // Draws this cell
 WorldImage draw() {
   return new RectangleImage(40, 40, OutlineMode.SOLID, this.color);
 }
}

class ExamplesBridgIt {
 BridgItWorld game;

 void initGame() {
   this.game = new BridgItWorld(11);
 }

 void testGame(Tester t) {
   this.initGame();
   t.checkExpect(this.game.size, 11);
   t.checkExpect(this.game.grid.get(0).get(1).color, Color.red);
   t.checkExpect(this.game.grid.get(1).get(0).color, Color.green);
 }
}