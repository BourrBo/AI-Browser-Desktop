// FUN_14001b57c @ 14001b57c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_14001b57c(longlong param_1)

{
  undefined8 *puVar1;
  char cVar2;
  ulonglong uVar3;
  LPVOID pvVar4;
  undefined8 *puVar5;
  undefined1 auStack_58 [32];
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong local_20;
  ulonglong local_18;
  
  uVar3 = DAT_140071348 ^ (ulonglong)auStack_58;
  puVar5 = *(undefined8 **)(param_1 + 0x20);
  puVar1 = *(undefined8 **)(param_1 + 0x28);
  local_18 = uVar3;
  do {
    if (puVar5 == puVar1) {
      return uVar3 & 0xffffffffffffff00;
    }
    local_38 = (LPVOID)0x0;
    uStack_30 = 0;
    local_28 = 0;
    local_20 = 0;
    uVar3 = FUN_14002d22c((undefined1 (*) [32])L"-splash:");
    FUN_140001934(&local_38,(undefined8 *)L"-splash:",uVar3);
    uVar3 = FUN_1400246e4(puVar5,(short *)&local_38,0);
    cVar2 = (char)uVar3;
    if (7 < local_20) {
      pvVar4 = local_38;
      if ((0xfff < local_20 * 2 + 2) &&
         (pvVar4 = *(LPVOID *)((longlong)local_38 + -8),
         0x1f < (ulonglong)((longlong)local_38 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      uVar3 = thunk_FUN_14002d0c8(pvVar4);
    }
    if (cVar2 != '\0') {
      return CONCAT71((int7)(uVar3 >> 8),1);
    }
    puVar5 = puVar5 + 4;
  } while( true );
}

