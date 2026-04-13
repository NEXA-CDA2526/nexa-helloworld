package com.jad;

import com.jad.controller.Controller;
import com.jad.controller.IController;
import com.jad.model.IModel;
import com.jad.model.Model;
import com.jad.view.IView;
import com.jad.view.View;

public class Main {
    static void main() {
        IView view = new View();
        IModel model = new Model();
        IController controller = new Controller(view, model);
        controller.proceed();
    }
}
