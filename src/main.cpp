#include <QCoreApplication>
#include <QTimer>
#include <QDebug>

int main(int argc, char *argv[])
{
    QCoreApplication app(argc, argv);
    qInfo() << "Hello from Yocto + Qt";
    QTimer::singleShot(1000, &app, &QCoreApplication::quit);
    return app.exec();
}
