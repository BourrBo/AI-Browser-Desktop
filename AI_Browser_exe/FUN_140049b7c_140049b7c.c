// FUN_140049b7c @ 140049b7c

undefined8 FUN_140049b7c(longlong param_1,longlong param_2)

{
  undefined8 in_RAX;
  
  for (; param_1 != param_2; param_2 = param_2 + -0x10) {
    in_RAX = 0;
    if (*(longlong *)(param_2 + -8) != 0) {
      in_RAX = (*(code *)PTR__guard_dispatch_icall_1400553c8)(0);
    }
  }
  return CONCAT71((int7)((ulonglong)in_RAX >> 8),1);
}

