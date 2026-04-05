let stompClient = null;

//1. Connect to WebSocket
function connect(){
    const socket = new SockJS('http://localhost:9090/ws');
    stompClient = Stomp.over(socket);

    stompClient.connect({}, function (frame){
        setConnected(true);
        console.log('Connected: '+frame);

        //Subscribe to the /topic/messages channel
        stompClient.subscribe('/topic/messages', function(notification){
            showNotification(notification.body);
        });
    }, function(error){
        setConnected(false);
        console.error('STOMP error: '+error);
    });
}

//2. Send message via REST API
async function sendMessage(){
    const input = document.getElementById('messageInput');
    const message = input.value;

    if (message && stompClient){
        try{
            const response = await fetch('http://localhost:9090/send',{
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(message)
            });
            if (response.ok){
                input.value = '';
            }
        }catch (error){
            console.error('Error sending message: ',error);
        }
    }
}

//3. UI Helpers
function setConnected(connected){
    const status = document.getElementById('status');
    status.innerText = connected ? '● Connected' : '○ Disconnected';
    status.className = connected ? 'status-indicator online':'status-indicator offline'
}

function showNotification(message){
    const feed = document.getElementById('messageFeed');
    const msgElement = document.createElement('div');
    msgElement.className = 'message-card bubble-in';
    msgElement.innerHTML = `
        <span class="timestamp">${new Date().toLocaleString()}</span>   
        <p>${message}</p>
    `;
    feed.prepend(msgElement);
}

//Event Listeners
document.getElementById('sendBtn').addEventListener('click',sendMessage);
document.getElementById('messageInput').addEventListener('keypress', (e)=>{
    if (e.key==='Enter') sendMessage();
});

//Initial Connection
connect();