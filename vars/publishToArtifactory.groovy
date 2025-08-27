def call(Map config = [:]) {
    withCredentials([usernamePassword(credentialsId: config.credsId,
                                      usernameVariable: 'JFROG_USER',
                                      passwordVariable: 'JFROG_PASS')]) {
        sh """
        curl -u $JFROG_USER:$JFROG_PASS -T ${config.file} ${config.serverUrl}/artifactory/${config.repoPath}
        """
    }
}
