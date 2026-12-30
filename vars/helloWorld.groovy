def call(){
    
    sh"""
        whoami
        curl iconfig.me
        echo "Hello Shared Library"
    """
}