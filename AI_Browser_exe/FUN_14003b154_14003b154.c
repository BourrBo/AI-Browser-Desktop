// FUN_14003b154 @ 14003b154

ulong FUN_14003b154(longlong param_1,undefined8 *param_2)

{
  ulonglong uVar1;
  DWORD DVar2;
  uint uVar3;
  ulong uVar4;
  ulong *puVar5;
  LPWSTR lpBuffer;
  longlong lVar6;
  
  DVar2 = GetFullPathNameW((LPCWSTR)*param_2,*(DWORD *)(param_1 + 0x18),*(LPWSTR *)(param_1 + 0x10),
                           (LPWSTR *)0x0);
  uVar1 = (ulonglong)DVar2;
  if (DVar2 == 0) {
LAB_14003b187:
    DVar2 = GetLastError();
    FUN_14002fe18(DVar2);
    puVar5 = __doserrno();
    uVar4 = *puVar5;
  }
  else {
    if (*(ulonglong *)(param_1 + 0x18) < uVar1) {
      if (*(char *)(param_1 + 0x28) != '\0') {
        FUN_14002d0c8(*(LPVOID *)(param_1 + 0x10));
        *(undefined1 *)(param_1 + 0x28) = 0;
      }
      lpBuffer = _malloc_base(uVar1 * 2 + 2);
      *(LPWSTR *)(param_1 + 0x10) = lpBuffer;
      uVar3 = ~-(uint)(lpBuffer != (LPWSTR)0x0) & 0xc;
      lVar6 = 0;
      if (uVar3 == 0) {
        lVar6 = uVar1 + 1;
      }
      *(bool *)(param_1 + 0x28) = uVar3 == 0;
      *(longlong *)(param_1 + 0x18) = lVar6;
      if (uVar3 != 0) {
        return uVar3;
      }
      DVar2 = GetFullPathNameW((LPCWSTR)*param_2,(DWORD)lVar6,lpBuffer,(LPWSTR *)0x0);
      if ((ulonglong)DVar2 == 0) goto LAB_14003b187;
      *(ulonglong *)(param_1 + 0x20) = (ulonglong)DVar2;
    }
    else {
      *(ulonglong *)(param_1 + 0x20) = uVar1;
    }
    uVar4 = 0;
  }
  return uVar4;
}

