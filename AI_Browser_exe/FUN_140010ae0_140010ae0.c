// FUN_140010ae0 @ 140010ae0

longlong * FUN_140010ae0(longlong *param_1,undefined8 *param_2)

{
  byte bVar1;
  longlong *plVar2;
  undefined8 local_28 [2];
  longlong local_18;
  
  FUN_140002234(param_1,local_28,param_2);
  if ((*(char *)(local_18 + 0x19) == '\0') &&
     (bVar1 = FUN_140003f74(param_2,(undefined8 *)(local_18 + 0x20)), bVar1 == 0)) {
    plVar2 = param_1 + 2;
    if (local_18 != *param_1) {
      plVar2 = (longlong *)(local_18 + 0x28);
    }
  }
  else {
    plVar2 = param_1 + 2;
  }
  return plVar2;
}

