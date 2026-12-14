// FUN_1400235bc @ 1400235bc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_1400235bc(void)

{
  undefined8 *puVar1;
  longlong *plVar2;
  LPVOID pvVar3;
  undefined8 *puVar4;
  undefined1 auStack_58 [32];
  LPVOID local_38 [3];
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  puVar1 = FUN_140023b44(local_38);
  puVar4 = puVar1;
  if (0xf < (ulonglong)puVar1[3]) {
    puVar4 = (undefined8 *)*puVar1;
  }
  plVar2 = FUN_14001309c(&DAT_1400730e0,puVar4,puVar1[2]);
  FUN_14001bc48(plVar2);
  if (0xf < local_20) {
    pvVar3 = local_38[0];
    if ((0xfff < local_20 + 1) &&
       (pvVar3 = *(LPVOID *)((longlong)local_38[0] + -8),
       0x1f < (ulonglong)((longlong)local_38[0] + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  return;
}

