// FUN_140047ebc @ 140047ebc

undefined8 FUN_140047ebc(uint param_1)

{
  bool bVar1;
  longlong lVar2;
  ulong *puVar3;
  __acrt_ptd *p_Var4;
  longlong lVar5;
  byte bVar6;
  longlong lVar7;
  ulonglong uVar8;
  ulonglong *puVar9;
  __acrt_ptd *p_Var10;
  undefined4 local_res10;
  
  p_Var4 = (__acrt_ptd *)0x0;
  p_Var10 = (__acrt_ptd *)0x0;
  local_res10 = 0;
  bVar1 = true;
  if (param_1 == 2) {
LAB_140047f13:
    if (param_1 == 2) {
      puVar9 = (ulonglong *)&DAT_140074598;
    }
    else if (param_1 == 6) {
LAB_140047fb5:
      puVar9 = &DAT_1400745a8;
      p_Var10 = p_Var4;
    }
    else if (param_1 == 0xf) {
      puVar9 = (ulonglong *)&DAT_1400745b0;
    }
    else if (param_1 == 0x15) {
      puVar9 = (ulonglong *)&DAT_1400745a0;
      p_Var10 = p_Var4;
    }
    else {
      if (param_1 == 0x16) goto LAB_140047fb5;
      puVar9 = (ulonglong *)0x0;
      p_Var10 = p_Var4;
    }
  }
  else {
    if (param_1 != 4) {
      if (param_1 != 6) {
        if ((param_1 == 8) || (param_1 == 0xb)) goto LAB_140047f43;
        if ((param_1 != 0xf) && ((param_1 != 0x15 && (param_1 != 0x16)))) goto LAB_140047f95;
      }
      goto LAB_140047f13;
    }
LAB_140047f43:
    p_Var10 = FUN_1400401cc();
    if (p_Var10 == (__acrt_ptd *)0x0) {
      return 0xffffffff;
    }
    lVar2 = *(longlong *)p_Var10;
    lVar5 = DAT_14005db80 * 0x10 + lVar2;
    for (; lVar2 != lVar5; lVar2 = lVar2 + 0x10) {
      if (*(uint *)(lVar2 + 4) == param_1) goto LAB_140047f90;
    }
    lVar2 = 0;
LAB_140047f90:
    if (lVar2 == 0) {
LAB_140047f95:
      puVar3 = __doserrno();
      *puVar3 = 0x16;
      FUN_14002d030();
      return 0xffffffff;
    }
    puVar9 = (ulonglong *)(lVar2 + 8);
    bVar1 = false;
  }
  lVar2 = 0;
  if (bVar1) {
    __acrt_lock(3);
  }
  uVar8 = *puVar9;
  if (bVar1) {
    bVar6 = (byte)DAT_140071348 & 0x3f;
    uVar8 = (uVar8 ^ DAT_140071348) >> bVar6 | (uVar8 ^ DAT_140071348) << 0x40 - bVar6;
  }
  if (uVar8 == 1) goto LAB_14004809e;
  if (uVar8 == 0) {
    if (bVar1) {
      __acrt_unlock(3);
    }
                    /* WARNING: Subroutine does not return */
    FUN_14003b898(3);
  }
  if ((param_1 < 0xc) && ((0x910U >> (param_1 & 0x1f) & 1) != 0)) {
    lVar2 = *(longlong *)(p_Var10 + 8);
    *(longlong *)(p_Var10 + 8) = 0;
    if (param_1 == 8) {
      p_Var4 = FUN_140040054();
      local_res10 = *(undefined4 *)(p_Var4 + 0x10);
      p_Var4 = FUN_140040054();
      *(undefined4 *)(p_Var4 + 0x10) = 0x8c;
      goto LAB_140048056;
    }
  }
  else {
LAB_140048056:
    if (param_1 == 8) {
      lVar5 = DAT_14005db88 * 0x10 + *(longlong *)p_Var10;
      lVar7 = DAT_14005db90 * 0x10 + lVar5;
      for (; lVar5 != lVar7; lVar5 = lVar5 + 0x10) {
        *(undefined8 *)(lVar5 + 8) = 0;
      }
      goto LAB_14004809e;
    }
  }
  *puVar9 = DAT_140071348;
LAB_14004809e:
  if (bVar1) {
    __acrt_unlock(3);
  }
  if (uVar8 != 1) {
    if (param_1 == 8) {
      p_Var4 = FUN_140040054();
      (*(code *)PTR__guard_dispatch_icall_1400553c8)(8,*(undefined4 *)(p_Var4 + 0x10));
    }
    else {
      (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1);
    }
    if (((param_1 < 0xc) && ((0x910U >> (param_1 & 0x1f) & 1) != 0)) &&
       (*(longlong *)(p_Var10 + 8) = lVar2, param_1 == 8)) {
      p_Var10 = FUN_140040054();
      *(undefined4 *)(p_Var10 + 0x10) = local_res10;
    }
  }
  return 0;
}

