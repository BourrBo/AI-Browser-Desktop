// FUN_14003b8f0 @ 14003b8f0

uint FUN_14003b8f0(uint param_1,__crt_locale_pointers *param_2)

{
  int iVar1;
  ulong *puVar2;
  uint uVar3;
  char local_res8;
  char local_res9;
  undefined1 local_resa;
  undefined2 local_res18;
  undefined1 local_res1a;
  longlong local_28;
  longlong *local_20 [2];
  char local_10;
  
  uVar3 = 0xffffffff;
  if (param_1 != 0xffffffff) {
    _LocaleUpdate::_LocaleUpdate((_LocaleUpdate *)&local_28,param_2);
    if (param_1 < 0x100) {
      uVar3 = (uint)*(byte *)(local_20[0][0x22] + (ulonglong)(param_1 & 0xff));
      if (local_10 != '\0') {
        *(uint *)(local_28 + 0x3a8) = *(uint *)(local_28 + 0x3a8) & 0xfffffffd;
      }
    }
    else {
      local_resa = 0;
      if (((int)local_20[0][1] < 2) ||
         (-1 < *(short *)(*local_20[0] + (ulonglong)((int)param_1 >> 8 & 0xff) * 2))) {
        puVar2 = __doserrno();
        iVar1 = 1;
        *puVar2 = 0x2a;
        local_res9 = '\0';
        local_res8 = (char)param_1;
      }
      else {
        iVar1 = 2;
        local_res8 = (char)(param_1 >> 8);
        local_res9 = (char)param_1;
      }
      local_res18 = 0;
      local_res1a = 0;
      iVar1 = __acrt_LCMapStringA((__crt_locale_pointers *)local_20,(ushort *)local_20[0][0x27],
                                  0x100,&local_res8,iVar1,&local_res18,3,
                                  *(UINT *)((longlong)local_20[0] + 0xc),1);
      uVar3 = param_1;
      if (iVar1 != 0) {
        uVar3 = (uint)(byte)local_res18;
        if (iVar1 != 1) {
          uVar3 = (uint)CONCAT11((byte)local_res18,local_res18._1_1_);
        }
      }
      if (local_10 != '\0') {
        *(uint *)(local_28 + 0x3a8) = *(uint *)(local_28 + 0x3a8) & 0xfffffffd;
      }
    }
  }
  return uVar3;
}

