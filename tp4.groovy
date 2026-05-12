pipeline {
    agent any
    stages {
        stage('build') {
            steps {
                echo 'Compilation en cours...'
            }
        }
         stage('Test') {
            steps {
                echo 'Tests en cours...'
            }
        }
          stage('Deploy') {
            steps {
                echo 'Déploiement en cours..'
            }
        }
    }
}