import http from 'k6/http';
import { sleep } from 'k6';

export default function () {
  http.get('http://192.168.0.33:9090/boards');
}
// 기본 테스트 (30명, 60초)
export let options = {
  vus: 30,
  duration: '60s',
};

// CMD 명령어 : docker run --rm -i -v "C:\:/scripts" grafana/k6 run /scripts/k6_script.js
