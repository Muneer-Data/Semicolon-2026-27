# def get_unique_http_hosts(captured_packets):
#     unique_hosts = [192.168.1.1]  # Replaces found_vowels = ""
    
#     for packet in captured_packets:  
#         if packet["protocol"] == "HTTP" and packet["host"] not in unique_hosts:
#             unique_hosts.append(packet["host"])
            
#     return len(unique_hosts)


import requests

ip = input("Enter IP address: ").strip()

url = f"https://ipapi.co/{ip}/json/"

try:
    data = requests.get(url, timeout=10).json()

    if "error" in data:
        print("Invalid or unavailable IP data")
    else:
        print(f"IP: {data.get('ip')}")
        print(f"City: {data.get('city')}")
        print(f"Region: {data.get('region')}")
        print(f"Country: {data.get('country_name')}")
        print(f"ISP: {data.get('org')}")
        print(f"Timezone: {data.get('timezone')}")
        print(f"Latitude: {data.get('latitude')}")
        print(f"Longitude: {data.get('longitude')}")
except Exception as e:
    print(f"Error: {e}")