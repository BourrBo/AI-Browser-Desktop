// FUN_14003b0e0 @ 14003b0e0

ulong FUN_14003b0e0(longlong param_1,undefined8 *param_2)

{
  DWORD DVar1;
  ulong uVar2;
  ulonglong uVar3;
  ulong *puVar4;
  
  DVar1 = GetFullPathNameW((LPCWSTR)*param_2,*(DWORD *)(param_1 + 0x18),*(LPWSTR *)(param_1 + 0x10),
                           (LPWSTR *)0x0);
  uVar3 = (ulonglong)DVar1;
  if (uVar3 == 0) {
    DVar1 = GetLastError();
    FUN_14002fe18(DVar1);
    puVar4 = __doserrno();
    uVar2 = *puVar4;
  }
  else if (*(ulonglong *)(param_1 + 0x18) < uVar3) {
    if (*(char *)(param_1 + 0x28) != '\0') {
      *(undefined1 *)(param_1 + 0x28) = 0;
    }
    puVar4 = __doserrno();
    *puVar4 = 0x22;
    uVar2 = 0x22;
    *(undefined1 *)(param_1 + 0x28) = 0;
    *(undefined8 *)(param_1 + 0x18) = 0;
  }
  else {
    *(ulonglong *)(param_1 + 0x20) = uVar3;
    uVar2 = 0;
  }
  return uVar2;
}

