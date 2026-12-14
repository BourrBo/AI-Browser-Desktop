// FUN_14001f300 @ 14001f300

bool FUN_14001f300(LPCWSTR param_1)

{
  DWORD DVar1;
  
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    param_1 = *(LPCWSTR *)param_1;
  }
  DVar1 = GetFileAttributesW(param_1);
  return DVar1 != 0xffffffff;
}

