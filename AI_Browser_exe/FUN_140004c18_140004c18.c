// FUN_140004c18 @ 140004c18

void FUN_140004c18(longlong param_1)

{
  LPVOID pvVar1;
  LPVOID pvVar2;
  longlong lVar3;
  
  if ((*(byte *)(param_1 + 0x70) & 1) != 0) {
    if (**(longlong **)(param_1 + 0x40) == 0) {
      lVar3 = **(longlong **)(param_1 + 0x38) + (longlong)**(int **)(param_1 + 0x50) * 2;
    }
    else {
      lVar3 = **(longlong **)(param_1 + 0x40) + (longlong)**(int **)(param_1 + 0x58) * 2;
    }
    pvVar1 = (LPVOID)**(longlong **)(param_1 + 0x18);
    pvVar2 = pvVar1;
    if ((0xfff < (ulonglong)((lVar3 - (longlong)pvVar1 >> 1) * 2)) &&
       (pvVar2 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  **(undefined8 **)(param_1 + 0x18) = 0;
  **(undefined8 **)(param_1 + 0x38) = 0;
  **(undefined4 **)(param_1 + 0x50) = 0;
  **(undefined8 **)(param_1 + 0x20) = 0;
  **(undefined8 **)(param_1 + 0x40) = 0;
  **(undefined4 **)(param_1 + 0x58) = 0;
  *(undefined8 *)(param_1 + 0x68) = 0;
  *(uint *)(param_1 + 0x70) = *(uint *)(param_1 + 0x70) & 0xfffffffe;
  return;
}

