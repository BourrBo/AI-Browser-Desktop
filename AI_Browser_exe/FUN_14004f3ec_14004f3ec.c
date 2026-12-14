// FUN_14004f3ec @ 14004f3ec

ulong FUN_14004f3ec(uint param_1,byte *param_2,uint param_3,char *param_4)

{
  int iVar1;
  undefined8 uVar2;
  longlong lVar3;
  ulong *puVar4;
  uint uVar5;
  int iVar6;
  int iVar7;
  uint local_res8 [2];
  
  iVar6 = 0;
  *param_4 = '\0';
  if (-1 < *(char *)((&DAT_140074170)[(longlong)(int)param_1 >> 6] + 0x38 +
                    (ulonglong)(param_1 & 0x3f) * 0x48)) {
    return 0;
  }
  if ((param_3 & 0x74000) == 0) {
    local_res8[0] = 0;
    uVar2 = FUN_14003d8cc(local_res8);
    if ((int)uVar2 != 0) {
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    if ((local_res8[0] & 0x74000) == 0) {
      param_3 = param_3 | 0x4000;
    }
    else {
      param_3 = param_3 | local_res8[0] & 0x74000;
    }
  }
  uVar5 = param_3 & 0x74000;
  iVar7 = 2;
  if (uVar5 == 0x4000) {
    *param_4 = '\0';
  }
  else if ((uVar5 - 0x10000 & 0xffffbfff) == 0) {
    if ((param_3 & 0x301) == 0x301) goto LAB_14004f4b3;
  }
  else if ((uVar5 - 0x20000 & 0xffffbfff) == 0) {
LAB_14004f4b3:
    *param_4 = '\x02';
  }
  else if ((uVar5 - 0x40000 & 0xffffbfff) == 0) {
    *param_4 = '\x01';
  }
  if ((param_3 & 0x70000) == 0) {
    return 0;
  }
  if ((*param_2 & 0x40) != 0) {
    return 0;
  }
  uVar5 = *(uint *)(param_2 + 4) & 0xc0000000;
  if (uVar5 == 0x40000000) {
LAB_14004f4f7:
    iVar1 = *(int *)(param_2 + 8);
    if ((iVar1 != 1) && (iVar1 != 2)) {
      if ((iVar1 == 3) || (iVar1 == 4)) {
        lVar3 = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,2);
        if (lVar3 != 0) {
          lVar3 = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,0);
          if (lVar3 == -1) goto LAB_14004f560;
          if ((*(uint *)(param_2 + 4) & 0x80000000) == 0) {
            return 0;
          }
          goto LAB_14004f575;
        }
      }
      else if (iVar1 != 5) {
        return 0;
      }
    }
    if (*param_4 == '\x01') {
      iVar7 = 3;
      local_res8[0] = 0xbfbbef;
    }
    else {
      if (*param_4 != '\x02') {
        return 0;
      }
      local_res8[0] = 0xfeff;
    }
    while (iVar1 = FUN_140043184(param_1,(wchar_t *)((longlong)local_res8 + (longlong)iVar6),
                                 iVar7 - iVar6), iVar1 != -1) {
      iVar6 = iVar6 + iVar1;
      if (iVar7 <= iVar6) {
        return 0;
      }
    }
    goto LAB_14004f560;
  }
  if (uVar5 != 0x80000000) {
    if (uVar5 != 0xc0000000) {
      return 0;
    }
    goto LAB_14004f4f7;
  }
LAB_14004f575:
  local_res8[0] = 0;
  iVar6 = FUN_14004452c(param_1,(LPWSTR)local_res8,3);
  if (iVar6 == -1) goto LAB_14004f560;
  if (iVar6 == 2) {
LAB_14004f5ae:
    if ((local_res8[0] & 0xffff) == 0xfffe) {
      puVar4 = __doserrno();
      *puVar4 = 0x16;
      goto LAB_14004f560;
    }
    if ((local_res8[0] & 0xffff) == 0xfeff) {
      lVar3 = FUN_140044bec(param_1,(LARGE_INTEGER)0x2,0);
      if (lVar3 != -1) {
        *param_4 = '\x02';
        return 0;
      }
      goto LAB_14004f560;
    }
  }
  else if (iVar6 == 3) {
    if (local_res8[0] == 0xbfbbef) {
      *param_4 = '\x01';
      return 0;
    }
    goto LAB_14004f5ae;
  }
  lVar3 = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,0);
  if (lVar3 != -1) {
    return 0;
  }
LAB_14004f560:
  puVar4 = __doserrno();
  return *puVar4;
}

