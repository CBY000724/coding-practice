import React, { useState } from "react";

export default function ChangeApp(props){
    const [text, setText] = useState("");
    const handleChange = (event) => {
        //고정적으로 해야 할 작업들 기술
        const result = props.onCustomChange(event);
        setText(result);//고정적으로 해야 할 작업들 기술
    };
    return (
        <div>
        <input type="text" onChange={handleChange} placeholder="입력하세요" />
        <p>결과: {text}</p>
        </div>
    );
}

