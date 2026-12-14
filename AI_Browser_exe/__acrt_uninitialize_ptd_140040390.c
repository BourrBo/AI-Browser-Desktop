// __acrt_uninitialize_ptd @ 140040390

/* Library Function - Single Match
    __acrt_uninitialize_ptd
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined4 __acrt_uninitialize_ptd(void)

{
  BOOL in_EAX;
  
  if (DAT_140071590 != 0xffffffff) {
    in_EAX = FlsFree(DAT_140071590);
    DAT_140071590 = 0xffffffff;
  }
  return CONCAT31((int3)((uint)in_EAX >> 8),1);
}

