package Interface.CloudStorageProvider;

public interface Storage {
	abstract void storage();
	
}

class AWSS3 implements Storage{

	@Override
	public void storage() {
		System.out.println("File Stored in Aws S3 Cloud Provider");
	}
	
}

class Google implements Storage {
	@Override
	public void storage() {
		System.out.println("File Stored in Google Cloud Provider");
	}
}

class CloudStorage implements Storage {
	@Override
	public void storage() {
		System.out.println("File Stored in Cloud StorageCloud Provider");
	}
}

class AzureBlobStorage implements Storage {
	@Override
	public void storage() {
		System.out.println("File Stored in Azure Blob Storage Cloud Provider");
	}
}

/*
 * 3. Cloud Storage Provider 
 * How would you design this using interfaces? Define
 * a CloudStorageProvider interface representing generic file storage
 * operations, implement it in separate adapter classes for AwsS3Storage,
 * GcpStorage, and AzureBlobStorage, and inject the selected provider into the
 * FileUploadService via configuration or dependency injection.
 
 
 * What methods would you define in the interface?
 * uploadFile(fileName, content) to store a file and return its key or identifier.
 * downloadFile(fileKey) to retrieve the stored file.
 * deleteFile(fileKey) to remove a file from storage.
 * getFileUrl(fileKey) to generate an access or pre-signed URL for the file.
 
 
 * How does this help in future maintenance?
 * Provider switching without rewrites: Moving from AWS S3 to Azure Blob Storage
 * or GCP only requires changing which implementation is configured, leaving all
 * business logic untouched.
 * 
 * Isolated SDK updates: Changes or deprecations in a specific cloud provider's
 * SDK only affect that provider's adapter class.
 * 
 * Simpler local testing: A local or in-memory implementation can be swapped in
 * during development and automated testing without connecting to live cloud
 * storage.
 */
