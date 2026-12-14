// FUN_14001d8dc @ 14001d8dc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001d8dc(void)

{
  undefined8 ***pppuVar1;
  undefined1 auStack_58 [32];
  undefined8 **local_38 [2];
  ulonglong local_28;
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  FUN_14001d9ac(local_38);
  if (local_28 < 0x103) {
    FUN_140018a4c(local_38,0x103 - local_28,0);
  }
  else {
    local_28 = 0x103;
    pppuVar1 = local_38;
    if (7 < local_20) {
      pppuVar1 = (undefined8 ***)local_38[0];
    }
    *(undefined2 *)((longlong)pppuVar1 + 0x206) = 0;
  }
  pppuVar1 = local_38;
  if (7 < local_20) {
    pppuVar1 = (undefined8 ***)local_38[0];
  }
  FUN_140027850((undefined8 *)u_Unknown_1400710c0,pppuVar1,local_28);
  if (local_28 * 2 < 0x208) {
    u_Unknown_1400710c0[local_28] = L'\0';
    FID_conflict__Tidy_deallocate((longlong *)local_38);
    return;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140026aa8();
}

