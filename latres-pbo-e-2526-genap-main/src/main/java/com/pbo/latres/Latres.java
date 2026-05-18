/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.pbo.latres;

import com.pbo.latres.controller.TodoController;
import com.pbo.latres.model.TodoRepoMySQL;
import com.pbo.latres.model.TodoRepository;
import com.pbo.latres.view.TodoView;

/**
 *
 * @author farhannivta
 */
public class Latres {

    public static void main(String[] args) {
        TodoRepository repository =
            new TodoRepoMySQL();

        TodoView view = new TodoView();

        new TodoController(repository, view);
    }
}
    
