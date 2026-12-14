// FUN_14001f044 @ 14001f044

void FUN_14001f044(longlong *param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  
  puVar1 = (undefined8 *)param_1[1];
  if (puVar1 == (undefined8 *)param_1[2]) {
    FUN_14001f0b8(param_1,puVar1,param_2);
  }
  else {
    *puVar1 = 0;
    puVar1[1] = 0;
    puVar1[2] = 0;
    puVar1[3] = 0;
    FUN_140027850(puVar1,param_2,0x20);
    param_2[2] = 0;
    param_2[3] = 7;
    *(undefined2 *)param_2 = 0;
    param_1[1] = param_1[1] + 0x20;
  }
  return;
}

