const amqp = require('amqplib');
module.exports = { startConsumer };

async function startConsumer() {
    const connection = await amqp.connect('amqp://localhost');
    const channel = await connection.createChannel();
    const queue = 'reservation-queue';

    await channel.assertQueue(queue, { durable: true });
    console.log('En attente de messages RabbitMQ...');

    channel.consume(queue, (msg) => {
        if (msg !== null) {
            console.log('Message reçu:', msg.content.toString());
            channel.ack(msg);
        }
    });
}

startConsumer().catch(console.error);