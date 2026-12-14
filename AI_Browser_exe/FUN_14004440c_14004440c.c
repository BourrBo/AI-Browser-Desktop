// FUN_14004440c @ 14004440c

int FUN_14004440c(uint param_1,LPWSTR param_2,uint param_3)

{
  bool bVar1;
  int iVar2;
  ulong *puVar3;
  
  if (param_1 == 0xfffffffe) {
    puVar3 = __doserrno();
    *puVar3 = 0;
    puVar3 = __doserrno();
    *puVar3 = 9;
    return -1;
  }
  if (((int)param_1 < 0) || (DAT_140074570 <= param_1)) {
    bVar1 = false;
  }
  else {
    bVar1 = true;
  }
  if (bVar1) {
    if ((*(byte *)((&DAT_140074170)[(longlong)(int)param_1 >> 6] + 0x38 +
                  (ulonglong)(param_1 & 0x3f) * 0x48) & 1) != 0) {
      if (param_3 < 0x80000000) {
        __acrt_lowio_lock_fh(param_1);
        iVar2 = -1;
        if ((*(byte *)((&DAT_140074170)[(longlong)(int)param_1 >> 6] + 0x38 +
                      (ulonglong)(param_1 & 0x3f) * 0x48) & 1) == 0) {
          puVar3 = __doserrno();
          *puVar3 = 9;
          puVar3 = __doserrno();
          *puVar3 = 0;
        }
        else {
          iVar2 = FUN_14004452c(param_1,param_2,param_3);
        }
        __acrt_lowio_unlock_fh(param_1);
        return iVar2;
      }
      puVar3 = __doserrno();
      *puVar3 = 0;
      puVar3 = __doserrno();
      *puVar3 = 0x16;
      goto LAB_140044492;
    }
  }
  puVar3 = __doserrno();
  *puVar3 = 0;
  puVar3 = __doserrno();
  *puVar3 = 9;
LAB_140044492:
  FUN_14002d030();
  return -1;
}

