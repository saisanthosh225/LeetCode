package com.leetcode.medium;

import java.util.LinkedList;
import java.util.Queue;

class Room {
    int r, c, layer;

    public Room (int r, int c, int layer) {
        this.r = r;
        this.c = c;
        this.layer = layer;
    }
}

class FillRooms {
    public static void main(String a[]) {
        int[][] rooms = {{2147483647,-1,0,2147483647},
                {2147483647,2147483647,2147483647,-1},
                {2147483647,-1,2147483647,-1},
                {0,-1,2147483647,2147483647}};
        wallsAndGates(rooms);
    }

    private static void wallsAndGates(int[][] rooms) {
        if (rooms.length == 0 || rooms[0].length == 0) {
            return;
        }

        int[] x = {0, 0, -1, 1};
        int[] y = {-1, 1, 0, 0};
        Queue<Room> queue = new LinkedList<>();
        for (int i = 0; i < rooms.length; i++) {
            for (int j = 0; j < rooms[0].length; j++) {
                if (rooms[i][j] == 0) {
                    queue.add(new Room(i, j , 0));
                }
            }
        }

        int max = 0;
        while (!queue.isEmpty()) {
            Room current = queue.poll();

           // max = Math.max(current.layer, max);

            for (int i = 0; i < x.length; i++) {
                int r = current.r + x[i];
                int c = current.c + y[i];

                if (isValidCell(rooms, r, c) && rooms[r][c] == Integer.MAX_VALUE) {
                    System.out.println(current.layer);
                    queue.add(new Room(r, c, current.layer + 1));
                    rooms[r][c] = current.layer + 1;
                }
            }
        }
    }

    private static boolean isValidCell(int[][] rooms, int i , int j){
        if (i < 0 || i >= rooms.length || j < 0 || j >= rooms[0].length) {
            return  false;
        }
        return true;
    }
}