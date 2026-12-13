
pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {

        stage('Build') {
            steps {
                git 'https://github.com/jglick/simple-maven-project-with-tests.git'

                bat 'mvn -Dmaven.test.failure.ignore=true clean package'
            }

            post {
                success {
                    junit '**/target/surefire-reports/TEST-*.xml'
                    archiveArtifacts 'target/*.jar'
                }
            }
        }

        stage('Deploy to Dev') {
            steps {
                echo 'Deploy to Dev'
            }
        }

        stage('Run Sanity API Automation Test on DEV') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    git 'https://github.com/Nitya-Testing/RestAssuredPracticeFramework.git'

                    bat 'mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testrunners/testng_sanity.xml -Denv=dev'
                }
            }
        }

        stage('Deploy to QA') {
            steps {
                echo 'Deploy to QA done'
            }
        }

        stage('Run Regression API Automation Tests on QA') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    git 'https://github.com/Nitya-Testing/RestAssuredPracticeFramework.git'

                    bat 'mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testrunners/testng_regression.xml -Denv=qa'
                }
            }
        }

        stage('Publish Allure Reports') {
            steps {
                script {
                    allure([
                        includeProperties: false,
                        jdk: '',
                        properties: [],
                        reportBuildPolicy: 'ALWAYS',
                        results: [[path: 'allure-results']]
                    ])
                }
            }
        }

        stage('Publish Testng HTML Report') {
            steps {
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: false,
                    keepAll: true,
                    reportDir: 'target',
                    reportFiles: 'index.html',
                    reportName: 'HTML API Regression Report on QA',
                    reportTitles: 'API Test HTML Report'
                ])
            }
        }

        stage('Deploy to Stage') {
            steps {
                echo 'Deploy to Stage'
            }
        }

        stage('Sanity API Automation Test on Stage') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    git 'https://github.com/Nitya-Testing/RestAssuredPracticeFramework.git'

                    bat 'mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testrunners/testng_sanity.xml -Denv=stage'
                }
            }
        }

        stage('Publish sanity Testng Report') {
            steps {
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: false,
                    keepAll: true,
                    reportDir: 'target',
                    reportFiles: 'index.html',
                    reportName: 'HTML API Sanity Testng Report On Stage',
                    reportTitles: 'Testng HTML Report on Stage'
                ])
            }
        }

        stage('Deploy to PROD') {
            steps {
                echo 'Deploy to PROD'
            }
        }

        stage('Sanity API Automation Test on PROD') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    git 'https://github.com/Nitya-Testing/RestAssuredPracticeFramework.git'

                    bat 'mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testrunners/testng_sanity.xml -Denv=prod'
                }
            }
        }
    }
}
