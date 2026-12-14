// FUN_14004fa88 @ 14004fa88

ulong FUN_14004fa88(undefined4 *param_1,uint *param_2,LPCWSTR param_3,uint param_4,int param_5,
                   byte param_6)

{
  byte *pbVar1;
  undefined4 uVar2;
  uint uVar3;
  DWORD DVar4;
  ulong uVar5;
  undefined1 (*pauVar6) [16];
  ulong *puVar7;
  HANDLE pvVar8;
  ulonglong uVar9;
  byte bVar10;
  uint uVar11;
  char local_a8 [8];
  undefined1 local_a0 [16];
  undefined8 local_90;
  byte local_88;
  undefined8 local_80;
  ulonglong local_78;
  ulonglong local_70;
  _SECURITY_ATTRIBUTES local_68;
  undefined8 local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  
  pauVar6 = (undefined1 (*) [16])FUN_14004f66c((byte *)&local_48,param_4,param_5,param_6);
  local_a0 = *pauVar6;
  DVar4 = local_a0._12_4_;
  local_90 = *(undefined8 *)pauVar6[1];
  local_70 = local_a0._8_8_ >> 0x20;
  local_80 = local_90;
  if (DVar4 == 0xffffffff) {
    puVar7 = __doserrno();
    *puVar7 = 0;
    *param_2 = 0xffffffff;
    goto LAB_14004fb09;
  }
  uVar3 = _alloc_osfhnd();
  *param_2 = uVar3;
  if (uVar3 == 0xffffffff) {
    puVar7 = __doserrno();
    *puVar7 = 0;
    *param_2 = 0xffffffff;
    puVar7 = __doserrno();
    *puVar7 = 0x18;
    goto LAB_14004fb09;
  }
  uVar11 = (uint)((ulonglong)local_90 >> 0x20) | (uint)local_90;
  local_78 = (ulonglong)uVar11;
  local_68.bInheritHandle = ~(param_4 >> 7) & 1;
  *param_1 = 1;
  local_68.nLength = 0x18;
  local_68.lpSecurityDescriptor = (LPVOID)0x0;
  pvVar8 = CreateFileW(param_3,local_a0._4_4_,DVar4,&local_68,local_a0._8_4_,uVar11,(HANDLE)0x0);
  uVar3 = local_a0._4_4_;
  if (pvVar8 == (HANDLE)0xffffffffffffffff) {
    if (((local_a0._4_4_ & 0xc0000000) == 0xc0000000) && ((param_4 & 1) != 0)) {
      uVar2 = local_a0._8_4_;
      uVar3 = local_a0._4_4_ & 0x7fffffff;
      local_a0._0_8_ = local_a0._0_8_ & 0x7fffffffffffffff;
      pvVar8 = CreateFileW(param_3,SUB84(local_a0._0_8_,4),DVar4,&local_68,uVar2,uVar11,(HANDLE)0x0)
      ;
      if (pvVar8 != (HANDLE)0xffffffffffffffff) goto LAB_14004fc20;
    }
    pbVar1 = (byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x38 +
                     (ulonglong)(*param_2 & 0x3f) * 0x48);
    *pbVar1 = *pbVar1 & 0xfe;
    DVar4 = GetLastError();
    FUN_14002fe18(DVar4);
  }
  else {
LAB_14004fc20:
    DVar4 = GetFileType(pvVar8);
    if (DVar4 != 0) {
      if (DVar4 == 2) {
        bVar10 = local_a0[0] | 0x40;
      }
      else {
        bVar10 = local_a0[0];
        if (DVar4 == 3) {
          bVar10 = local_a0[0] | 8;
        }
      }
      FUN_140049f00(*param_2,pvVar8);
      local_88 = bVar10 | 1;
      local_a0[0] = local_88;
      *(byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x38 +
               (ulonglong)(*param_2 & 0x3f) * 0x48) = local_88;
      *(undefined1 *)
       ((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x39 + (ulonglong)(*param_2 & 0x3f) * 0x48)
           = 0;
      if (((param_4 & 2) == 0) || (uVar5 = truncate_ctrl_z_if_present(*param_2), uVar5 == 0)) {
        local_48 = local_a0._0_8_;
        uStack_40 = local_a0._8_8_;
        local_a8[0] = '\0';
        local_38 = local_80;
        uVar5 = FUN_14004f3ec(*param_2,(byte *)&local_48,param_4,local_a8);
        uVar11 = *param_2;
        if (uVar5 == 0) {
          *(char *)((&DAT_140074170)[(longlong)(int)uVar11 >> 6] + 0x39 +
                   (ulonglong)(uVar11 & 0x3f) * 0x48) = local_a8[0];
          uVar9 = (ulonglong)(*param_2 & 0x3f);
          pbVar1 = (byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x3d + uVar9 * 0x48);
          *pbVar1 = *pbVar1 ^ ((byte)(param_4 >> 0x10) ^
                              *(byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x3d +
                                       uVar9 * 0x48)) & 1;
          if (((local_88 & 0x48) == 0) && ((param_4 & 8) != 0)) {
            pbVar1 = (byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x38 +
                             (ulonglong)(*param_2 & 0x3f) * 0x48);
            *pbVar1 = *pbVar1 | 0x20;
          }
          if (((uVar3 & 0xc0000000) == 0xc0000000) && ((param_4 & 1) != 0)) {
            CloseHandle(pvVar8);
            uVar2 = local_a0._8_4_;
            local_a0._0_8_ = CONCAT44(uVar3,local_a0._0_4_) & 0x7fffffffffffffff;
            pvVar8 = CreateFileW(param_3,SUB84(local_a0._0_8_,4),(DWORD)local_70,&local_68,uVar2,
                                 (DWORD)local_78,(HANDLE)0x0);
            if (pvVar8 == (HANDLE)0xffffffffffffffff) {
              DVar4 = GetLastError();
              FUN_14002fe18(DVar4);
              pbVar1 = (byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x38 +
                               (ulonglong)(*param_2 & 0x3f) * 0x48);
              *pbVar1 = *pbVar1 & 0xfe;
              FUN_14004a128(*param_2);
              goto LAB_14004fb09;
            }
            *(HANDLE *)
             ((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x28 +
             (ulonglong)(*param_2 & 0x3f) * 0x48) = pvVar8;
          }
          return 0;
        }
      }
      else {
        uVar11 = *param_2;
      }
      FUN_140042594(uVar11);
      return uVar5;
    }
    DVar4 = GetLastError();
    FUN_14002fe18(DVar4);
    pbVar1 = (byte *)((&DAT_140074170)[(longlong)(int)*param_2 >> 6] + 0x38 +
                     (ulonglong)(*param_2 & 0x3f) * 0x48);
    *pbVar1 = *pbVar1 & 0xfe;
    CloseHandle(pvVar8);
    if (DVar4 == 0) {
      puVar7 = __doserrno();
      *puVar7 = 0xd;
    }
  }
LAB_14004fb09:
  puVar7 = __doserrno();
  return *puVar7;
}

