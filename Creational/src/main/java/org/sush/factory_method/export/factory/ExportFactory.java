package org.sush.factory_method.export.factory;

import org.sush.factory_method.export.ExportFile;

public abstract class  ExportFactory {

    public abstract ExportFile exportFile(String fileType);

}
