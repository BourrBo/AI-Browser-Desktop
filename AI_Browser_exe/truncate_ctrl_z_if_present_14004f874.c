// truncate_ctrl_z_if_present @ 14004f874

/* Library Function - Single Match
    int __cdecl truncate_ctrl_z_if_present(int)
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

int __cdecl truncate_ctrl_z_if_present(int param_1)

{
  byte bVar1;
  int iVar2;
  ulong uVar3;
  LARGE_INTEGER LVar4;
  ulong *puVar5;
  longlong lVar6;
  WCHAR local_res8 [4];
  
  bVar1 = *(byte *)((&DAT_140074170)[(longlong)param_1 >> 6] + 0x38 +
                   (ulonglong)(param_1 & 0x3f) * 0x48);
  if (((bVar1 & 0x48) == 0) && ((char)bVar1 < '\0')) {
    LVar4.QuadPart = FUN_140044bec(param_1,(LARGE_INTEGER)0xffffffffffffffff,2);
    if (LVar4.QuadPart == -1) {
      puVar5 = __doserrno();
      if (*puVar5 == 0x83) goto LAB_14004f923;
    }
    else {
      local_res8[0] = L'\0';
      iVar2 = FUN_14004452c(param_1,local_res8,1);
      if ((iVar2 == 0) && (local_res8[0] == L'\x1a')) {
        iVar2 = FUN_140051378(param_1,LVar4);
        if (iVar2 == -1) goto LAB_14004f8d6;
      }
      lVar6 = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,0);
      if (lVar6 != -1) goto LAB_14004f923;
    }
LAB_14004f8d6:
    puVar5 = __doserrno();
    uVar3 = *puVar5;
  }
  else {
LAB_14004f923:
    uVar3 = 0;
  }
  return uVar3;
}

