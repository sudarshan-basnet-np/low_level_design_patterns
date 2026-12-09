package org.sush.factory_method.import_file.factory;

import org.sush.factory_method.import_file.ImportFile;

public abstract class ImportFactory {

    public abstract ImportFile getFile(String fileType);
}
