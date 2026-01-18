pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/your-username/dagster-jenkins.git'
            }
        }

        stage('Setup Python') {
            steps {
                sh '''
                python -m venv venv
                . venv/bin/activate
                pip install -r requirements.txt
                '''
            }
        }

        stage('Run Dagster') {
            steps {
                sh '''
                . venv/bin/activate
                dagster job execute -f dagster_project/jobs.py -j simple_pipeline
                '''
            }
        }
    }
}
