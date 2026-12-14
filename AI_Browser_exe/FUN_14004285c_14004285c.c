// FUN_14004285c @ 14004285c

undefined8 FUN_14004285c(undefined8 param_1,uint *param_2,undefined8 *param_3,uint *param_4)

{
  uint uVar1;
  BOOL BVar2;
  DWORD DVar3;
  HANDLE hFile;
  ulong *puVar4;
  undefined8 uVar5;
  
  __acrt_lowio_lock_fh(*param_2);
  uVar1 = *(uint *)*param_3;
  if ((*(byte *)((&DAT_140074170)[(longlong)(int)uVar1 >> 6] + 0x38 +
                (ulonglong)(uVar1 & 0x3f) * 0x48) & 1) != 0) {
    hFile = (HANDLE)FUN_14004a1e4(uVar1);
    BVar2 = FlushFileBuffers(hFile);
    uVar5 = 0;
    if (BVar2 != 0) goto LAB_1400428d3;
    DVar3 = GetLastError();
    puVar4 = __doserrno();
    *puVar4 = DVar3;
  }
  puVar4 = __doserrno();
  *puVar4 = 9;
  uVar5 = 0xffffffff;
LAB_1400428d3:
  __acrt_lowio_unlock_fh(*param_4);
  return uVar5;
}

