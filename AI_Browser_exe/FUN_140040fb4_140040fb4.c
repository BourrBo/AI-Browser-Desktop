// FUN_140040fb4 @ 140040fb4

void FUN_140040fb4(int param_1)

{
  ulong *puVar1;
  
  if (param_1 == 1) {
    puVar1 = __doserrno();
    *puVar1 = 0x21;
  }
  else if ((param_1 == 2) || (param_1 == 3)) {
    puVar1 = __doserrno();
    *puVar1 = 0x22;
  }
  return;
}

