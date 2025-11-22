package com.youvegotnigel.sudoku;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class MiniSodukuTest extends SudokuSolver{

    private final int[][] board = new int[GRID_SIZE][GRID_SIZE];
    private final String AUT_URL = "https://www.linkedin.com/games/mini-sudoku";

    private WebDriver driver;

    @BeforeTest
    private void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(AUT_URL);
    }


    private String getXpath(int row, int col) {
        return "//input[@id='f"+ col + row +"']";
    }

    private void readPuzzle(){

        for (int row=0; row<GRID_SIZE; row++){
            for(int col=0; col<GRID_SIZE; col++){

                String cellVal = driver.findElement(By.xpath(getXpath(row,col))).getAttribute("value");

                if(cellVal.equals("") || cellVal.equals(null)){
                    cellVal = "0";
                }
                board[row][col] = Integer.parseInt(cellVal);
            }
        }
    }

}
