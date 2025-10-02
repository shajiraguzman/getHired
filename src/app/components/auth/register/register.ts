import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router'; 


interface NewUser {
  name: string;
  email: string;
  password: string;
};

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterModule],
  templateUrl: './register.html',
  styleUrl: './register.css'
})

export class Register {
  user: NewUser = {name: '', email: '', password: ''};

  onSubmit() {
    console.log(this.user);
  }
}
