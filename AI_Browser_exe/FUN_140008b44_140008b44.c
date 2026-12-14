// FUN_140008b44 @ 140008b44

longlong * FUN_140008b44(longlong *param_1,longlong *param_2,undefined8 *param_3)

{
  LPVOID pvVar1;
  byte bVar2;
  undefined8 *puVar3;
  longlong *plVar4;
  undefined8 *local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  LPVOID local_30;
  undefined8 *local_28;
  undefined8 uStack_20;
  longlong local_18;
  
  FUN_140002234(param_1,&local_28,param_3);
  if ((*(char *)(local_18 + 0x19) == '\0') &&
     (bVar2 = FUN_140003f74(param_3,(undefined8 *)(local_18 + 0x20)), bVar2 == 0)) {
    *param_2 = local_18;
    *(undefined1 *)(param_2 + 1) = 0;
    return param_2;
  }
  if (param_1[1] != 0x492492492492492) {
    local_48 = param_3;
    puVar3 = FUN_140007bf8(&local_38,param_1,*param_1,&DAT_140055e2c,&local_48);
    pvVar1 = local_30;
    plVar4 = (longlong *)puVar3[1];
    puVar3[1] = 0;
    if (local_30 != (LPVOID)0x0) {
      FUN_1400020b8((longlong)local_30 + 0x28,(longlong)local_30 + 0x28,
                    *(longlong **)(*(longlong *)((longlong)local_30 + 0x28) + 8));
      thunk_FUN_14002d0c8(*(LPVOID *)((longlong)pvVar1 + 0x28));
      if (local_30 != (LPVOID)0x0) {
        thunk_FUN_14002d0c8(local_30);
      }
    }
    local_48 = local_28;
    uStack_40 = uStack_20;
    plVar4 = FUN_1400047e0(param_1,(longlong *)&local_48,plVar4);
    *param_2 = (longlong)plVar4;
    *(undefined1 *)(param_2 + 1) = 1;
    return param_2;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004c04();
}

