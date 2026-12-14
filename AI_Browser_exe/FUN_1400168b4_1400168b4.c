// FUN_1400168b4 @ 1400168b4

longlong * FUN_1400168b4(longlong param_1,longlong *param_2)

{
  undefined8 *local_20;
  ulonglong local_18;
  
  *param_2 = 0;
  param_2[1] = 0;
  param_2[2] = 0;
  param_2[2] = 0;
  param_2[3] = 0xf;
  *(undefined1 *)param_2 = 0;
  FUN_1400142a4(param_1,(longlong *)&local_20);
  if (local_20 != (undefined8 *)0x0) {
    if (local_18 < 0x10) {
      param_2[2] = local_18;
      FUN_140027850(param_2,local_20,local_18);
      *(undefined1 *)(local_18 + (longlong)param_2) = 0;
    }
    else {
      FUN_1400132f8(param_2,local_18,0,local_20);
    }
  }
  return param_2;
}

